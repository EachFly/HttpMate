package com.github.jeraxxxxxxx.httpmate

import com.github.jeraxxxxxxx.httpmate.model.RestApiItem
import com.github.jeraxxxxxxx.httpmate.ui.RestApiSearchDialog
import com.intellij.openapi.ui.DialogWrapper
import com.intellij.psi.PsiElement
import com.intellij.psi.SmartPointerManager
import com.intellij.testFramework.PlatformTestUtil
import com.intellij.testFramework.fixtures.BasePlatformTestCase
import com.intellij.ui.SearchTextField
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import javax.swing.JLabel
import javax.swing.JList
import javax.swing.SwingUtilities

class EmptyQueryTest : BasePlatformTestCase() {
    private fun rows(): List<RestApiItem> {
        val target: PsiElement = myFixture.addFileToProject("Routes.java", "class Routes {}")
        val pointer = SmartPointerManager.createPointer(target)
        return List(77) { RestApiItem("GET", "/Orders/$it", "Routes.java", it, pointer) }
    }

    private fun RestApiSearchDialog.field(name: String): Any =
        javaClass.getDeclaredField(name).apply { isAccessible = true }.get(this)

    private fun withDialog(check: (RestApiSearchDialog, JList<*>, SearchTextField, JLabel) -> Unit) {
        val dialog = RestApiSearchDialog(project, emptyList())
        try {
            check(dialog, dialog.field("list") as JList<*>, dialog.preferredFocusedComponent as SearchTextField,
                dialog.field("statusLabel") as JLabel)
        } finally {
            if (!dialog.isDisposed) dialog.close(DialogWrapper.CANCEL_EXIT_CODE)
        }
    }

    private fun pumpUntil(ready: () -> Boolean) {
        val end = System.nanoTime() + TimeUnit.SECONDS.toNanos(5)
        while (!ready() && System.nanoTime() < end) {
            PlatformTestUtil.dispatchAllEventsInIdeEventQueue()
            Thread.sleep(2)
        }
        assertTrue(ready())
    }

    fun testEmptyFirstPageReadyImmediatelyWithNoFullTraversal() = withDialog { dialog, list, _, status ->
        val rows = rows()
        var reads = 0
        val observed = object : AbstractList<RestApiItem>() {
            override val size = rows.size
            override fun get(index: Int): RestApiItem {
                reads++
                return rows[index]
            }
        }
        dialog.showLoading()
        dialog.setItems(observed)
        assertEquals(50, list.model.size)
        assertTrue(reads <= 50)
        assertEquals(rows.take(50), (0 until 50).map { list.model.getElementAt(it) })
        assertSame(rows.first(), list.selectedValue)
        assertTrue(status.text.contains("77"))
        assertTrue(dialog.isOKActionEnabled)
        dialog.setItems(emptyList())
        assertEquals(0, list.model.size)
        assertFalse(dialog.isOKActionEnabled)
    }

    fun testClearAfterFilteredResultsRestoresPageAndInvalidatesQueuedQuery() = withDialog { dialog, list, input, status ->
        val rows = rows()
        dialog.showLoading()
        input.text = "/Orders/76"
        dialog.setItems(rows)
        pumpUntil { list.selectedValue === rows.last() }
        assertEquals(1, list.model.size)
        input.text = "missing"
        input.text = "   "
        assertEquals(50, list.model.size)
        assertSame(rows.first(), list.selectedValue)
        assertTrue(status.text.contains("77"))
        val until = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(450)
        pumpUntil { System.nanoTime() >= until }
        assertSame(rows.first(), list.selectedValue)
        input.text = "/Orders/75"
        pumpUntil { list.selectedValue === rows[75] }
        assertSame(rows[75].element, (list.selectedValue as RestApiItem).element)
        dialog.close(DialogWrapper.CANCEL_EXIT_CODE)
        dialog.setItems(emptyList())
    }

    fun testClearWhileIndexIsBeingBuilt() = withDialog { dialog, list, input, status ->
        val rows = rows()
        val entered = CountDownLatch(1)
        val release = CountDownLatch(1)
        val exited = CountDownLatch(1)
        val observed = object : AbstractList<RestApiItem>() {
            override val size = rows.size
            override fun get(index: Int): RestApiItem {
                if (index == 55 && !SwingUtilities.isEventDispatchThread() && entered.count != 0L) {
                    entered.countDown()
                    try {
                        check(release.await(5, TimeUnit.SECONDS))
                    } finally {
                        exited.countDown()
                    }
                }
                return rows[index]
            }
        }
        var staleSelection = false
        list.addListSelectionListener { if (list.selectedValue === rows.last()) staleSelection = true }
        dialog.setItems(observed)
        input.text = "/Orders/76"
        try {
            pumpUntil { entered.count == 0L }
            input.text = ""
            assertEquals(50, list.model.size)
            assertSame(rows.first(), list.selectedValue)
            assertTrue(status.text.contains("77"))
        } finally {
            release.countDown()
        }
        pumpUntil { exited.count == 0L }
        val until = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(450)
        pumpUntil { System.nanoTime() >= until }
        assertSame(rows.first(), list.selectedValue)
        input.text = "/Orders/75"
        pumpUntil { list.selectedValue === rows[75] }
        assertFalse(staleSelection)
    }

    fun testBlankKeepsLoadingAndStoppedStatus() = withDialog { dialog, list, input, status ->
        dialog.showLoading()
        val loading = status.text
        input.text = "  "
        assertEquals(loading, status.text)
        dialog.scanStopped("Incomplete")
        input.text = ""
        assertEquals("Incomplete", status.text)
        assertEquals(0, list.model.size)
        assertFalse(dialog.isOKActionEnabled)
    }
}

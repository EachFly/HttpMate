# HttpMate Changelog

## [Unreleased]

## [1.2.13] - 2026-12-13

### Fixed / 修复

- Show the first 50 REST endpoints immediately after scanning when the search field is blank. Clearing the field restores the list without waiting for the search debounce.
- 搜索框为空时，扫描完成后立即显示前 50 条 REST 接口。清空搜索框后立即恢复列表，无需等待搜索防抖。
- Build the search index only on the first non-blank query. Pending searches cannot overwrite the restored list.
- 首次输入有效搜索词时才构建搜索索引，避免旧查询覆盖清空后恢复的列表。

### Changed / 变更

- Updated the Gradle Wrapper to 9.9.3, the IntelliJ Platform Gradle plugin to 2.20.1, the Qodana Gradle plugin to 2026.3.1 and the Qodana Action to 2026.3.2.
- Gradle Wrapper 升级至 9.9.3，IntelliJ Platform Gradle 插件升级至 2.20.1，Qodana Gradle 插件和 Action 分别升级至 2026.3.1 和 2026.3.2。

## [1.2.12] - 2026-11-13

### Fixed / 修复

- Open REST search immediately with a loading state and cancel background scanning when the window closes.
- REST 搜索窗口立即显示加载状态，关闭窗口时取消后台扫描。
- Reuse inheritance queries across batches and build the JAX-RS locator index once per scan; invalidate scan caches after PSI changes.
- 扫描批次间复用继承查询，JAX-RS 定位索引每次扫描只构建一次；PSI 变化后使缓存失效，避免过期结果。
- Reuse the active search window per project, including while a canceled scan is stopping; cache direct inheritance edges and effective method mappings.
- 每个项目复用已有搜索窗口，取消中的扫描退出前不启动新扫描；复用直接继承关系和实际控制器的方法映射。
- Skip irrelevant files before loading PSI during fallback scanning and bound retries for files that keep changing.
- 后备扫描在加载 PSI 前排除无关文件，并限制持续编辑中文件的重试次数。
- Cancel stale search filtering cooperatively, reuse normalized paths, and rank only the best 50 results while retaining the full match count.
- 搜索输入变化时及时停止过期过滤，复用路径标准化结果，仅保留排名前 50 项，同时准确显示总匹配数。
- Bound route expansion and scan result growth, deduplicate incrementally, and explicitly report incomplete scans instead of silently truncating routes.
- 为路由展开和扫描结果增长增加规模保护、逐步去重；超过限制时明确提示扫描未完成，不静默截断接口。

## [1.2.11] - 2026-11-11

### Changed / 变更

- Updated the IntelliJ Platform Gradle plugin from 2.19.0 to 2.20.0.
- IntelliJ Platform Gradle 插件从 2.19.0 升级至 2.20.0。
- Updated the Gradle Wrapper from 9.8.2 to 9.9.0 and aligned the wrapper generation setting with the installed version.
- Gradle Wrapper 从 9.8.2 升级至 9.9.0，同步 Wrapper 生成配置，避免重新生成时退回旧版本。

## [1.2.10] - 2026-11-03

### Fixed / 修复

- Resolved Spring interface and superclass mappings in the controller context, and followed transitive aliases in composed route annotations.
- 在实际控制器上下文中解析 Spring 接口和父类映射，并支持组合路由注解中的多层别名。
- Kept both root and locator routes for JAX-RS resources that serve in both roles.
- JAX-RS 资源兼作根资源和子资源时，保留两种访问路径。

- Tracked release drafts by their API ID, verified the tag and build commit, and repaired untagged drafts only when their automated origin and build identity could be verified.
- 按 API 返回的 ID 跟踪发布草稿并核对标签和构建提交；仅在能确认自动化来源和构建身份时恢复 untagged 草稿。
- Clarified release validation failures with the actual Git tag and plugin version instead of treating the release title as the tag.
- 发布校验失败时显示实际 Git 标签和插件版本，明确区分发布标题与标签，不绕过版本一致性检查。

### Changed / 变更

- Updated the Gradle setup action to v6.4.1 across CI workflows.
- CI 工作流统一升级 Gradle setup Action 至 v6.4.1。

## [1.2.9] - 2026-11-01

### Fixed / 修复

- Bound release drafts to the built commit, refreshed same-version automatic drafts with state-conflict checks, preserved published releases and manual notes, and uploaded uniquely named ZIPs without deleting old assets.
- 发布草稿绑定构建提交，同版本自动草稿支持更新并检查状态冲突；保留正式 Release 与手工说明，新 ZIP 按构建身份命名且不删除旧附件。
- Enabled Kotlin class/method generation through UAST and generated JSON strings for primitive and boxed character values.
- 通过 UAST 支持 Kotlin 类与方法的生成入口，为 char/Character 生成字符字符串示例。
- Shared Spring composed-mapping and alias resolution between search and documentation; skipped unresolved paths instead of assuming root routes.
- 搜索与文档共用 Spring 组合映射及别名解析，无法求值的路径不再被误当作根路径。
- Distinguished JAX-RS subresource locators from endpoints, joined statically resolvable child paths, and recognized entity parameters in request examples.
- 区分 JAX-RS 子资源定位方法与接口，拼接可静态解析的子资源路径，识别请求体参数并生成示例。
- Respected annotation namespaces/imports and evaluated constant Kotlin string templates in fallback scans.
- 后备扫描检查注解包名与导入，并解析由常量组成的 Kotlin 字符串模板。
- Used bound parameter names, getter constraints and validation groups in documentation, and escaped Markdown table cells.
- 文档采用实际绑定参数名、getter 校验约束与校验分组，并统一转义 Markdown 表格内容。

- Simplified three Kotlin collection call chains and used destructuring in two loops to resolve all five Qodana inspections.
- 简化三处 Kotlin 集合调用链，并在两处循环中采用解构声明，修复本次 Qodana 报告的五项检查问题。

### Tests / 测试

- Added 21 plugin regression tests for Kotlin generation, composed mappings, JAX-RS subresources, path resolution, validation and Markdown output, plus isolated release-script coverage for same-version updates, conflicts and non-destructive ZIP uploads.
- 新增 21 项插件回归测试，覆盖 Kotlin 生成、组合映射、JAX-RS 子资源、路径解析、校验与 Markdown 输出；发布脚本测试覆盖同版本更新、并发冲突及不删除旧包的 ZIP 上传。

## [1.2.8] - 2026-10-28

### Fixed / 修复

- Resolved REST annotation definitions from dependency classes, including binary-only libraries, while keeping endpoint search results limited to the project.
- 支持从依赖库（包括仅含 class 文件的依赖）查找 REST 注解定义，接口搜索结果仍限定在当前项目内。
- Evaluated constant references and concatenated paths in fallback scans without inventing root paths for unresolved expressions; retained Kotlin controllers with annotated primary constructors.
- 后备扫描支持常量引用与路径拼接，无法解析时不再误报根路径，并保留主构造器带注解的 Kotlin 控制器。
- Combined class-level and method-level Spring HTTP methods and retained identical endpoints declared in different files.
- 合并 Spring 类级与方法级 HTTP 请求方法，并保留不同文件中声明的同路径接口。
- Included source-file identity in generated filenames to prevent collisions between same-named classes across modules or source roots.
- 生成文件名加入源文件身份，避免跨模块或源码根目录的同名类互相覆盖。
- Resolved collection implementations and inherited generic arguments, preferred subclass fields over hidden superclass fields, and preserved scalar values and container shapes at recursion limits.
- 按继承关系识别集合实现类与泛型实参，同名字段优先使用子类定义，并在递归截断时保留基本值和容器结构。
- Used type-specific temporal JSON formats, including ISO formats for java.time values and date-only or time-only values where appropriate.
- JSON 日期时间示例按类型生成，java.time 类型采用对应 ISO 格式，日期与时间类型不再混入无关部分。
- Generated response documentation from the body of ResponseEntity/HttpEntity, aligned field tables with inherited generic types, and displayed explicit NotNull/NotBlank/NotEmpty field constraints.
- 响应文档展开 ResponseEntity/HttpEntity 的实际响应体，字段表格同步继承与泛型类型，并展示字段上的显式 NotNull/NotBlank/NotEmpty 必填约束。
- Replaced the buffered file-read append call with appendRange to address the reported Qodana inspection.
- 缓冲文件读取改用 appendRange，修复对应 Qodana 检查问题。

### Improved / 优化

- Made JSON and documentation generation use cancellable, write-priority reads; kept saving within the original background task and guarded queued UI work against cancellation and project disposal.
- JSON 与文档生成改用可取消、可为写操作让路的读任务；保存操作保留在原后台任务中，界面回调检查取消状态与项目生命周期。
- Saved generated files through temporary files and replacement to avoid partially overwriting existing output when generation is canceled.
- 生成文件通过临时文件写入后替换，避免取消时将已有输出写成不完整内容。

### Release Automation / 发布自动化

- Switched release publication to the published event so releases and pre-releases published from drafts can trigger plugin publication.
- 发布流程改为监听 published 事件，使从草稿发布的正式版与预发行版均可触发插件发布。
- Replaced broad draft deletion with current-version automatic-draft updates using managed changelog markers; preserved surrounding manual notes and skipped manual or unmarked drafts and published versions.
- 移除无差别删除草稿的逻辑，仅更新当前版本带标记的自动草稿；保留生成区块外的手工说明，并跳过手工或无标记草稿及已发布版本。
- Allowed release asset uploads to replace same-named files instead of failing on duplicate draft attachments.
- Release 附件上传支持替换同名文件，避免因草稿已有附件而直接失败。

### Tests / 测试

- Added regression coverage for binary dependency annotations, fallback constants and Kotlin constructors, generated filenames, temporal formats, collection inheritance, response wrappers, hidden fields, recursion limits, validation flags, and cancellation.
- 新增二进制依赖注解、后备扫描常量与 Kotlin 构造器、生成文件名、日期格式、集合继承、响应包装器、同名字段、递归截断、必填标记及取消行为的回归测试。
- Added isolated release-draft script tests covering ownership, pagination, manual-note preservation, and safe skipping without calling GitHub.
- 新增不连接 GitHub 的草稿脚本测试，覆盖归属判断、分页、手工说明保留与安全跳过。

## [1.2.7] - 2026-10-26

### Fixed / 修复

- Reworked fallback REST API scanning around declaration structure to distinguish class and method mappings, retain endpoints without class-level paths, and ignore mappings inside comments and strings.
- 按声明结构重构 REST API 兜底扫描，正确区分类与方法映射，保留没有类级路径的接口，并忽略注释和字符串中的伪映射。
- Resolved generic type arguments, including inherited generic fields, in default and mock JSON generation.
- 修复普通 JSON 与 Mock JSON 生成中的泛型实参解析，支持泛型父类字段。
- Corrected required-parameter documentation for optional request bindings, default values, Optional wrappers, and nullable annotations.
- 修正文档中可选请求绑定、默认值、Optional 类型及可空注解对应的参数必填标记。
- Preserved multiline string state when counting code lines to avoid misclassifying embedded comment markers.
- 代码行统计保留多行字符串状态，避免将字符串中的注释符号误判为注释。
- Routed REST API search navigation through the platform's OpenSourceUtil entry point to address newer IDE override-only API restrictions.
- REST API 搜索跳转改用平台 OpenSourceUtil 入口，适配新版 IDE 对仅允许重写 API 的调用限制。

### Improved / 优化

- Replaced blocking scan read actions with write-priority cancellable reads; moved fallback text parsing and statistics file I/O outside read locks.
- 扫描改用可为写操作让路的可取消读任务，并将兜底文本解析与统计文件读取移到读锁之外。

### Dependencies / 依赖升级

- Upgraded Gradle Wrapper from 9.8.0 to 9.8.2 and aligned the wrapper task configuration.
- 将 Gradle Wrapper 从 9.8.0 升级至 9.8.2，并同步 wrapper 任务配置。
- Upgraded the Kotlin JVM plugin from 2.4.20 to 2.4.21.
- 将 Kotlin JVM 插件从 2.4.20 升级至 2.4.21。

### Tests / 测试

- Added regression coverage for fallback scanning and navigation pointers, generic JSON fields, parameter required flags, and multiline string analysis.
- 新增兜底扫描与导航指针、JSON 泛型字段、参数必填标记及多行字符串统计的回归测试。

## [1.2.6] - 2026-10-10

### Dependencies / 依赖升级

- Upgraded Gradle Wrapper from 9.7.1 to 9.8.0 and aligned the wrapper task configuration.
- 将 Gradle Wrapper 从 9.7.1 升级至 9.8.0，并同步 wrapper 任务配置。
- Upgraded the IntelliJ Platform Gradle plugin from 2.18.1 to 2.19.0.
- 将 IntelliJ Platform Gradle 插件从 2.18.1 升级至 2.19.0。
- Upgraded Kover from 0.9.9 to 0.9.11.
- 将 Kover 从 0.9.9 升级至 0.9.11。
- Upgraded the Qodana Gradle plugin and `JetBrains/qodana-action` from 2026.2.1 to 2026.2.2.
- 将 Qodana Gradle 插件与 `JetBrains/qodana-action` 从 2026.2.1 升级至 2026.2.2。
- Upgraded `gradle/actions` from 6.3.0 to 6.4.0 across GitHub Actions workflows.
- 将 GitHub Actions 工作流中的 `gradle/actions` 从 6.3.0 升级至 6.4.0。
- Upgraded `jlumbroso/free-disk-space` from 1.3.1 to 2.0.0.
- 将 `jlumbroso/free-disk-space` 从 1.3.1 升级至 2.0.0。

## [1.2.5] - 2026-09-13

### Fixed / 修复

- Resolved eight Qodana inspection findings by removing unnecessary type arguments and redundant qualifiers, and simplifying a Gradle string literal with multi-dollar interpolation.
- 修复 Qodana 报告的 8 项检查问题：移除不必要的泛型参数与多余限定名，并使用多美元符号插值简化 Gradle 字符串。

### Dependencies / 依赖升级

- Upgraded the Kotlin JVM plugin from 2.4.10 to 2.4.20.
- 将 Kotlin JVM 插件从 2.4.10 升级至 2.4.20。
- Upgraded the Qodana Gradle plugin and `JetBrains/qodana-action` from 2026.2.0 to 2026.2.1.
- 将 Qodana Gradle 插件与 `JetBrains/qodana-action` 从 2026.2.0 升级至 2026.2.1。
- Upgraded `actions/setup-java` from 5 to 6 across GitHub Actions workflows.
- 将 GitHub Actions 工作流中的 `actions/setup-java` 从 5 升级至 6。

## [1.2.4] - 2026-08-25

### Improved / 优化

- Increased the Gradle Wrapper download timeout and retry count to improve build reliability on slower networks.
- 提高 Gradle Wrapper 下载超时时间与重试次数，改善慢速网络下的构建稳定性。
- Aligned the Qodana Community for JVM linter with the 2026.2 toolchain to eliminate CLI compatibility warnings.
- 将 Qodana Community for JVM linter 与 2026.2 工具链对齐，消除 CLI 版本兼容性警告。

### Dependencies / 依赖升级

- Upgraded Gradle Wrapper from 9.6.1 to 9.7.1 and aligned the wrapper task configuration.
- 将 Gradle Wrapper 从 9.6.1 升级至 9.7.1，并同步 wrapper 任务配置。
- Upgraded `gradle/actions` from 6 to 6.3.0 across GitHub Actions workflows.
- 将 GitHub Actions 工作流中的 `gradle/actions` 从 6 升级至 6.3.0。
- Upgraded the Qodana Gradle plugin and `JetBrains/qodana-action` from 2026.1.3 to 2026.2.0.
- 将 Qodana Gradle 插件与 `JetBrains/qodana-action` 从 2026.1.3 升级至 2026.2.0。

## [1.2.3] - 2026-07-24

### Improved / 优化

- **Icon System / 图标系统**:
  - Redesigned the plugin logo and all action icons around the bold Protocol Spark identity.
  - 以醒目的 Protocol Spark 视觉重绘插件 Logo 与全部功能图标。
  - Added distinct, transparent action icons and dedicated palettes for light and dark IDE themes.
  - 为浅色与深色 IDE 主题提供独立配色，并将功能图标统一为透明背景。

### Fixed / 修复

- **Code Quality / 代码质量**:
  - Resolved the nullable control-flow inspection reported by Qodana.
  - 修复 Qodana 报告的可空控制流检查问题。

### Changed / 变更

- **Release Automation / 发布自动化**:
  - Draft releases now load notes from the changelog section matching the current plugin version.
  - Draft Release 现在会读取与当前插件版本匹配的 changelog 章节。
  - Removed the obsolete Unreleased patching and changelog pull-request flow.
  - 移除旧的 Unreleased 回填与 changelog Pull Request 流程。

## [1.2.2] - 2026-07-21

### Fixed / 修复

- **REST API Scanning / REST API 扫描**:
  - Expanded multi-path and multi-method mappings into complete endpoint combinations.
  - 将多路径、多请求方法映射展开为完整的接口组合。
  - Resolved constant path expressions in Spring and JAX-RS annotations.
  - 支持解析 Spring 与 JAX-RS 注解中的常量路径表达式。
- **Generated Files / 生成文件**:
  - Added stable identity suffixes to generated JSON and Markdown filenames to prevent collisions between overloaded methods and same-named classes.
  - 为生成的 JSON 与 Markdown 文件名增加稳定标识，避免重载方法及同名类互相覆盖。
- **Code Line Statistics / 代码行统计**:
  - Added language-aware comment parsing for Python, YAML, properties, SQL, XML, HTML, Markdown, and C-style languages.
  - 新增针对 Python、YAML、properties、SQL、XML、HTML、Markdown 及 C 风格语言的注释识别。
  - Ensured each physical line is classified exactly once and prevented invalid stacked-bar widths.
  - 确保每个物理行仅归入一个类别，并避免统计图出现无效宽度。
- **Stability / 稳定性**:
  - Preserved IntelliJ cancellation semantics instead of reporting cancellations as errors.
  - 保留 IntelliJ 平台的取消语义，不再将用户取消误报为错误。
  - Made mock JSON decimal formatting locale-independent.
  - 修复 Mock JSON 小数格式受系统区域设置影响的问题。
  - Prevented stale asynchronous search tasks from replacing newer results.
  - 防止过期的异步搜索任务覆盖最新结果。

### Tests / 测试

- Added regression coverage for multi-path mappings, multiple HTTP methods, constant paths, filename collisions, locale-independent JSON, and multi-language comment analysis.
- 新增多路径、多请求方法、常量路径、文件名冲突、JSON 区域设置及多语言注释统计的回归测试。

## [1.2.1] - 2026-06-21

### Dependencies / 依赖升级

- Upgraded `org.jetbrains.kotlin.jvm` from 2.3.21 to 2.4.0
- Upgraded `org.jetbrains.qodana` from 2026.1.0 to 2026.1.3
- Upgraded `JetBrains/qodana-action` from 2026.1.0 to 2026.1.3
- Upgraded `codecov/codecov-action` from 6 to 7
- Upgraded `actions/checkout` from 6 to 7
- Upgraded Gradle Wrapper from 9.5.1 to 9.6.0

## [1.2.0] - 2026-05-14

### Added / 新增

- **Toggle Case / 命名风格切换**:
  - Added "Toggle Case" action to switch between camelCase, snake_case, SCREAMING_SNAKE_CASE, PascalCase, and kebab-case via popup menu.
  - 新增「Toggle Case」功能，支持通过弹出菜单在 camelCase、snake_case、SCREAMING_SNAKE_CASE、PascalCase 和 kebab-case 之间快速切换。
  - Default shortcut: `Ctrl + Shift + Alt + U`. Select text and trigger to see all available conversions.
  - 默认快捷键：`Ctrl + Shift + Alt + U`，选中文本后触发即可查看所有可用转换。
  - Includes intelligent word splitting with acronym awareness (e.g., `XMLParser` → `xml`, `parser`).
  - 包含智能分词能力，可正确处理缩写词（如 `XMLParser` → `xml`、`parser`）。

### Fixed / 修复

- **Code Quality / 代码质量**:
  - Resolved Qodana code inspection warnings across multiple files: removed unused property modifiers, redundant nullable return types, redundant qualifier names, and unnecessary explicit type arguments.
  - 修复了多个文件中的 Qodana 代码检查告警：移除了未使用的属性修饰符、冗余的可空返回类型、冗余的限定符名称和不必要的显式类型参数。

### Dependencies / 依赖升级

- Upgraded `org.jetbrains.intellij.platform` from 2.14.0 to 2.16.0
- Upgraded `org.jetbrains.qodana` from 2025.3.2 to 2026.1.0
- Upgraded `JetBrains/qodana-action` from 2025.3.2 to 2026.1.0
- Upgraded Gradle Wrapper from 9.4.1 to 9.5.1

## [1.1.3] - 2026-04-24

### Fixed / 修复

- **Search / 搜索**:
  - Excluded HTTP method types (e.g., GET, POST) from search filtering and highlighting to improve search accuracy.
  - 在搜索过滤和高亮中排除了 HTTP 方法类型（如 GET、POST），以提高路径搜索的准确性。

### Dependencies / 依赖升级

- Upgraded Kotlin JVM plugin from 2.3.20 to 2.3.21

## [1.1.2] - 2026-04-21

### Added / 新增

- **UI / 界面**:
  - Created a brand new independent brand logo for HttpMate.
  - 为 HttpMate 设计了全新的独立品牌 Logo，与 API 搜索功能图标进行了视觉分离。

### Improved / 优化

- **Search / 搜索**:
  - Implemented an intelligent ranking strategy that prioritizes exact substring matches over fuzzy subsequence matches.
  - 引入智能打分排序策略，连续子串匹配的结果会优先显示在模糊匹配结果之前。
  - Enhanced search keyword highlighting to seamlessly highlight continuous substrings.
  - 优化搜索关键词高亮逻辑，完美支持连续子串的完整高亮。

## [1.1.1] - 2026-04-16

### Added / 新增

- **Code Line Statistics / 代码行统计**:
  - Added support for directly analyzing single files.
  - 添加了直接对单文件进行行数分析的支持。
  - Added "By File" detail table to view exact percentages for individual files.
  - 新增 "By File" 详情表，可直观浏览每个独立文件在总行数中的占比。
- **UI / 界面**:
  - Added specific UI icons for Code Statistics, Generate JSON, and Generate API Doc actions.
  - 为代码统计、JSON 生成与 API 文档生成操作设计并添加了专属 UI 图标。

### Improved / 优化

- **Performance / 性能**:
  - Re-engineered `JTable` data models to use native numeric renderers; table sorting with 50,000+ rows is now absolutely instantaneous.
  - 重写了底层 `JTable` 数据类型的渲染绑定，原生数值排序让哪怕面对超过 5万 个文件的目录分析，点击表头也能瞬时响应无卡顿。

## [1.1.0] - 2026-04-15

### Added / 新增

- **Code Line Statistics / 代码行统计**:
  - Added "Code Line Statistics" action under the HttpMate context menu in Project view.
  - 在 Project 视图的 HttpMate 右键菜单中新增了「Code Line Statistics」功能。
  - Right-click any directory or package to recursively analyze all source files.
  - 右键任意目录或 Package 即可递归分析其下所有源文件。
  - Counts total lines, code lines, comment lines (`//` and `/* */`), and blank lines with percentages.
  - 统计总行数、代码行数、注释行数（支持 `//` 和 `/* */`）、空行数及各部分百分比。
  - Results displayed in a custom dialog with summary panel, color-coded stacked bar chart, and sortable detail table grouped by file extension.
  - 结果以自定义弹窗展示，包含汇总面板、彩色比例条形图和按文件后缀分组的可排序明细表格。
  - Supports 25+ file extensions including `.java`, `.kt`, `.xml`, `.json`, `.py`, `.go`, `.rs`, etc.
  - 支持 25+ 种文件后缀，包括 `.java`、`.kt`、`.xml`、`.json`、`.py`、`.go`、`.rs` 等。
  - Background execution with progress bar and cancellation support.
  - 后台执行，带进度条和取消支持。

## [1.0.0] - 2026-03-22

### Fixed

- Refined action context resolution so class-level JSON generation also works for Java record files.
- Stabilized class-level API documentation generation on the first right-click invocation by committing documents before resolving PSI and reloading PSI from smart pointers in background tasks.
- Improved REST annotation detection to recognize annotations even when only short names are immediately available during PSI resolution.
- Replaced deprecated `Query.iterator()` usage in REST API scanning.
- Replaced deprecated `ReadAction.compute(ThrowableComputable)` calls with supported synchronous read actions.

### Improved

- Reworked REST API scanning to avoid one long read action by collecting candidates first and resolving them in batches.
- Removed PSI access from search result rendering hot paths by snapshotting display data up front.
- Moved JSON and API documentation generation off the EDT into background tasks.
- Cleaned up document generation output, restored readable section titles, and reduced field expansion noise to class-local instance fields.
- Added regression tests for REST scanning, Markdown generation, record-class context resolution, and method-priority action resolution.

## [0.0.16] - 2026-03-19

### Improved / 优化

- **Search Navigation / 搜索导航**:
  - Enhanced REST API search with fuzzy subsequence matching (e.g., typing `apiinfo` to match `/api/user/info`)
  - 优化 REST API 搜索功能，支持模糊子序列匹配（如输入 `apiinfo` 即可匹配 `/api/user/info`）
  - Added precise highlighting for fuzzy-matched characters in search results
  - 在搜索结果中支持对模糊匹配字符的精确高亮显示

## [0.0.15] - 2026-03-19

### Fixed / 修复

- **Thread Safety / 线程安全**:
  - Moved REST API scanning from EDT to background thread with progress indicator
  - 将 REST API 扫描从 EDT 移至后台线程并显示进度条
  - Fixed `PsiElement` memory leak by using `SmartPsiElementPointer` in `RestApiItem`
  - 使用 `SmartPsiElementPointer` 修复 `RestApiItem` 中的 `PsiElement` 内存泄漏
  - Moved file I/O operations in `GenerateDocAction` to pooled thread
  - 将 `GenerateDocAction` 中的文件 I/O 操作移至线程池

### Improved / 优化

- **Concurrency / 并发安全**:
  - Made `HttpMateProjectService` statistics thread-safe with `AtomicInteger` and `ConcurrentHashMap`
  - 使用 `AtomicInteger` 和 `ConcurrentHashMap` 使统计信息线程安全
  - Added `ReadAction` wrapper in search filter for safe PSI access
  - 在搜索过滤中添加 `ReadAction` 包装以安全访问 PSI

- **Performance / 性能**:
  - Cached `MethodIcon` instances in `RestApiIcons` to reduce GC pressure
  - 缓存 `MethodIcon` 实例以减少 GC 压力

- **Consistency / 一致性**:
  - Replaced hardcoded recursion depth in `DefaultJsonGenerator` with `AppConstants`
  - 将 `DefaultJsonGenerator` 中的硬编码递归深度替换为 `AppConstants`
  - Added `getActionUpdateThread()` override to `RestApiSearchAction`
  - 为 `RestApiSearchAction` 添加了 `getActionUpdateThread()` 重写

## [0.0.14] - 2026-03-18

### Dependencies / 依赖升级

- Upgraded `org.jetbrains.intellij.platform` from `2.12.0` to `2.13.1`
- Upgraded `org.jetbrains.kotlin.jvm` from `2.3.10` to `2.3.20`
- Upgraded `org.jetbrains.qodana` from `2025.3.1` to `2025.3.2`
- Upgraded `JetBrains/qodana-action` from `2025.3.1` to `2025.3.2`

## [0.0.13] - 2026-01-27

### Improved / 优化

- **Menu Structure / 菜单结构**:
  - Grouped all HttpMate features under a single "HttpMate" submenu in context menus
  - 将所有 HttpMate 功能聚合到右键菜单的 "HttpMate" 二级菜单中
  - Menu now appears at the top of the context menu (was at the bottom)
  - 菜单现在显示在右键菜单顶部（之前在底部）
  - Added HttpMate logo icon to the menu group
  - 为菜单组添加了 HttpMate logo 图标

- **Code Quality / 代码质量**:
  - Added KDoc documentation to public methods in `RestApiScanner`, `DocGenerator`, and `GenerateDocAction`
  - 为 `RestApiScanner`, `DocGenerator` 和 `GenerateDocAction` 的公共方法添加了 KDoc 文档
  - Refactored `scanFallback()` into smaller helper methods for better maintainability
  - 将 `scanFallback()` 重构为更小的辅助方法以提高可维护性
  - Extracted regex patterns to class-level properties
  - 将正则表达式模式提取为类级属性
  - Created centralized `Constants.kt` for REST annotations and app constants
  - 创建了集中管理 REST 注解和应用常量的 `Constants.kt`

## [0.0.12] - 2025-12-25

### Fixed / 修复

- **Compatibility / 兼容性**:
  - Fixed deprecated `Query.iterator()` usage in `RestApiScanner.scan()`
  - 修复了 `RestApiScanner.scan()` 中使用已弃用的 `Query.iterator()` 方法
  - Replaced with recommended `findAll()` method for better IntelliJ Platform compatibility
  - 替换为推荐的 `findAll()` 方法以提高 IntelliJ Platform 兼容性

- **Tests / 测试**:
  - Updated unit tests to use refactored `HttpMateProjectService`
  - 更新单元测试以使用重构后的 `HttpMateProjectService`
  - Replaced obsolete test methods with actual service functionality tests
  - 用实际服务功能测试替换了过时的测试方法

## [0.0.11] - 2025-12-17

### Dependencies / 依赖升级

- Upgraded Kotlin JVM plugin from 2.2.21 to 2.3.0
- Upgraded Kover plugin from 0.9.3 to 0.9.4
- Upgraded Qodana plugin from 2025.2.3 to 2025.2.4
- Upgraded GitHub Actions upload-artifact from v5 to v6
- Upgraded JetBrains/qodana-action from 2025.2.3 to 2025.2.4

## [0.0.10] - 2025-12-04

### Added / 新增

- **Project Service / 项目服务**:
  - Refactored `MyProjectService` to `HttpMateProjectService` with enhanced functionality.
  - 将 `MyProjectService` 重构为 `HttpMateProjectService`,增强了功能。
  - Added configuration management (output directory, auto-open, etc.).
  - 添加了配置管理(输出目录、自动打开等)。
  - Added generation statistics tracking (total docs, last generation time, file list).
  - 添加了生成统计跟踪(总文档数、最后生成时间、文件列表)。
  - Centralized document output path management.
  - 集中管理文档输出路径。

### Changed / 变更

- **Keyboard Shortcuts / 快捷键**:
  - Changed REST API search shortcut from `Alt + |` to `Ctrl + \`.
  - 将 REST API 搜索快捷键从 `Alt + |` 改为 `Ctrl + \`。
  - `Ctrl + Alt + H` remains as alternative shortcut.
  - `Ctrl + Alt + H` 保持为备用快捷键。

### Improved / 改进

- Updated all documentation (README, plugin description) to reflect new shortcuts.
- 更新了所有文档(README、插件描述)以反映新的快捷键。
- Integrated project service into document generation workflow.
- 将项目服务集成到文档生成工作流中。

## [0.0.9] - 2025-12-01

### Added / 新增

- **Validation Annotation Support / 验证注解支持**:
  - Added "Length" column to request parameters table.
  - 为请求参数表格添加了"长度"列。
  - Extract length constraints from validation annotations (@Size, @Length, @Min, @Max, @DecimalMin, @DecimalMax, @Pattern).
  - 从验证注解中提取长度约束信息（@Size, @Length, @Min, @Max, @DecimalMin, @DecimalMax, @Pattern）。
  - Support both javax.validation and jakarta.validation packages.
  - 同时支持 javax.validation 和 jakarta.validation 包。

- **Nested Type Independent Tables / 嵌套类型独立表格**:
  - Nested custom types now display as independent tables instead of tree structure.
  - 嵌套的自定义类型现在以独立表格形式显示,而不是树形结构。
  - Support up to 3 levels of nesting with recursive processing.
  - 支持最多3层嵌套,采用递归处理。
  - Each nested type has its own table with type name header.
  - 每个嵌套类型都有独立的表格和类型名称标题。

### Fixed / 修复

- **Duplicate Notifications / 重复通知**:
  - Fixed duplicate success notifications when generating class-level documentation.
  - 修复了生成类级别文档时出现两次成功通知的问题。
  - Now shows single notification with method count and file path.
  - 现在只显示一次通知,包含方法数量和文件路径。

### Improved / 改进

- Added `bin/` directory to .gitignore to prevent tracking IDE output.
- 将 `bin/` 目录添加到 .gitignore,防止跟踪 IDE 输出。

## [0.0.8] - 2025-11-30

### Added / 新增

- **API Documentation / 接口文档**:
  - Added "Http-Mate Generate API Doc" action to generate Markdown documentation for Controller methods.
  - 添加了 "Http-Mate Generate API Doc" 功能，可为 Controller 方法生成 Markdown 格式的接口文档。

## [0.0.7] - 2025-11-27

### Added / 新增

- **Plugin Icon / 插件图标**:
  - Added a brand new plugin icon and logo (resized to standard 40x40/80x80).
  - 添加了全新的插件图标和 Logo（已调整为标准的 40x40/80x80 尺寸）。

### Fixed / 修复

- **Metadata / 元数据**:
  - Added project URL to the plugin overview.
  - 在插件概览中添加了项目地址。

## [0.0.6] - 2025-11-26

### Added / 新增

- **Mock JSON Generation / Mock JSON 生成**:
  - Added "Http-Mate Generate Mock JSON" action to generate JSON with random test data (Strings, Numbers, Dates, Collections).
  - 添加了 "Http-Mate Generate Mock JSON" 功能，可生成包含随机测试数据的 JSON 文件。

## [0.0.5] - 2025-11-26

### Improved / 优化

- **Search Performance / 搜索性能**:
  - Limited search results to top 50 items to prevent UI lag with large datasets (e.g., 1000+ APIs).
  - 限制搜索结果仅显示前 50 条，以解决大量数据下的 UI 卡顿问题。
- **User Experience / 用户体验**:
  - Typing in the search list now automatically refocuses to the search field.
  - 在搜索结果列表中输入字符会自动将焦点切回搜索框。

### Fixed / 修复

- **JSON Generation / JSON 生成**:
  - Fixed `BigDecimal` generating as an object. Now generates as a number (e.g., `0.0`).
  - 修复了 `BigDecimal` 生成为对象的问题，现在生成为数字类型（如 `0.0`）。

## [0.0.4] - 2025-11-25

### Added / 新增

- **JSON Generation / JSON 生成**:
  - Added "Http-Mate Generate JSON" action to generate JSON files for Java classes.
  - 添加了 "Http-Mate Generate JSON" 功能，可为 Java 类生成 JSON 文件。
- **API Count Display / API 数量显示**:
  - Added a status label showing found/total API count in the search dialog.
  - 在搜索弹窗中添加了 API 数量统计显示。

### Improved / 优化

- **Search Performance / 搜索性能**:
  - Implemented debounce and asynchronous filtering for smoother search experience.
  - 实现了防抖和异步过滤，搜索体验更流畅。
- **User Experience / 用户体验**:
  - Supported `ESC` key to close the search dialog.
  - 支持使用 `ESC` 键关闭搜索弹窗。

### Fixed / 修复

- **JSON Generation Logic / JSON 生成逻辑**:
  - Fixed primitive types (e.g., Integer) generating as objects.
  - 修复了基本类型生成为对象的问题。
  - Fixed Date/Time formatting to use current time string.
  - 修复了日期时间格式化问题，现在生成当前时间字符串。
- **Search Functionality / 搜索功能**:
  - Fixed search result updates in modal dialogs.
  - 修复了模态弹窗中搜索结果更新的问题。

## [0.0.3] - 2025-11-24

### Added / 新增

- **JSON Generation / JSON 生成**:
  - Added "Http-Mate Generate JSON" action.
  - 添加了 "Http-Mate Generate JSON" 功能。

## [0.0.2] - 2025-11-24

### Added / 新增

- **Search Highlighting / 搜索高亮**:
  - Keywords in search results are now highlighted in **bold blue** for easier identification.
  - 搜索结果中的关键词现在会以**蓝色粗体**高亮显示，便于快速识别。
- **Dialog Size Persistence / 弹窗尺寸记忆**:
  - The plugin now remembers the size of the search dialog after you resize it.
  - 插件现在会记住你调整后的搜索弹窗大小。

### Fixed / 修复

- **JAX-RS Support / JAX-RS 支持**:
  - Fixed an issue where JAX-RS methods were incorrectly identified as "ALL". Now correctly parses `@GET`, `@POST`, etc.
  - 修复了 JAX-RS 方法被错误识别为 "ALL" 的问题。现在能正确解析 `@GET`, `@POST` 等注解。

## [0.0.1] - 2025-11-23

### Added / 新增

- **REST API Search / REST API 搜索**:
  - Quickly search for REST APIs using `Alt + |` (or `Ctrl + Alt + H`).
  - 使用 `Alt + |` (或 `Ctrl + Alt + H`) 快速搜索 REST API。
- **Framework Support / 框架支持**:
  - Full support for Spring Boot (`@RequestMapping`, `@GetMapping`, etc.) and JAX-RS (`@Path`, `@GET`, etc.).
  - 全面支持 Spring Boot 和 JAX-RS 注解。
- **Fallback Scanning / 后备扫描**:
  - Implemented a regex-based fallback scanner to find APIs even when the project has compilation errors.
  - 实现了基于正则的后备扫描机制，即使项目编译报错也能找到 API。
- **Visual Enhancements / 视觉增强**:
  - Added colored icons to distinguish different HTTP methods (e.g., Blue for GET, Green for POST).
  - 添加了彩色图标以区分不同的 HTTP 方法（如 GET 为蓝色，POST 为绿色）。
- **Navigation / 导航**:
  - Press `Enter` to navigate directly to the API definition.
  - 按 `Enter` 键直接跳转到 API 定义处。

### Fixed / 修复

- **Runtime Errors / 运行时错误**:
  - Fixed `SecurityException: setContextClassLoader` by optimizing JVM arguments.
  - 通过优化 JVM 参数修复了 `SecurityException` 报错。
- **Encoding / 编码**:
  - Fixed console character encoding issues (garbled text).
  - 修复了控制台输出乱码问题。
- **Shortcuts / 快捷键**:
  - Fixed shortcut conflicts and invalid keymap definitions in `plugin.xml`.
  - 修复了快捷键冲突和 `plugin.xml` 中的无效定义。

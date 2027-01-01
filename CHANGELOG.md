# 更新日志 / Changelog

All notable changes to **FancyPad (`Hyacine0336/FancyXiaoAiType`)** are documented in this file.  
本文件记录 **FancyPad（`Hyacine0336/FancyXiaoAiType`）** 分支的所有重要变更。

- Format: [Keep a Changelog](https://keepachangelog.com/en/1.1.0/)
- Versioning / 版本命名规则：`<上游版本号>-<崩铁角色英文名>`（`<upstream-version>-<Honkai: Star Rail character English name>`），例如 `1.3.3-Firefly`。APK 文件名不再附加 `versionCode` 后缀（`FancyPad-1.3.3-Firefly.apk`），内部 `versionCode` 保持单调递增（当前为 `10040`），以便直接覆盖更新。

---

## [1.3.3-Firefly] - 2027-01-01

> Based on upstream `1.3.3` (`e2bea77`) · Asset: **`FancyPad-1.3.3-Firefly.apk`** · `versionCode = 10040`  
> 基于上游 `1.3.3`（`e2bea77`） · 产物：**`FancyPad-1.3.3-Firefly.apk`** · `versionCode = 10040`

### 中文

#### 同步上游 `1.3.3` (Upstream Sync)
- **「解锁手机版小部件」官方实现**：新增独立「小部件」卡片与 `HOME_PHONE_WIDGETS_ENABLED` 开关；开启时平板推荐页采用手机单列布局（最大 `344dp`）、钻石格补齐「趣味装扮」，并通过 `phoneModel` / `phoneDevice` 伪装拉取完整手机端卡片流。
- **修复付费小部件详情页「正在努力适配中」（`32007`）**：开启手机版小部件时放开 `MamlConfigUtil` 静态 Boolean 字段，确保 `supportPay` 正确上报。
- **更换 / 编辑小部件弹层重构**：宽屏下强制 `AnchorBottomSheetBehavior` 回归底部 sheet，收紧内容高度与 `350dp` 预览容器并补偿 MIUI autodensity。
- **购买跳转闪退兜底**：未购买小组件跳转主题商店触发 `ActivityNotFoundException` 时改为弹窗提示；设置页开启开关时弹出 `GlassDialog` 说明。
- **桌面 Native 与 Dock 增强**（`home_unlock.cpp`，切换为 `c++_static`）：拆分手机版小部件与快捷功能适配、支持 `4x1`/`2x1` 占格比例与圆角、`inotify` 自动补丁；一级新增「系统桌面」入口，支持 Dock 最近任务数量（`0..10`）与工作台模式全宽直角 Windows 风格底栏。
- **其他修复**：右键菜单改用屏幕坐标定位（兼容分屏/平行窗口与 `showAtLocation(parent=null)`）；文件选择器 `PickMainNavigatorActivity` 跳过 hover/按下遮罩与热重载修复。

#### 本分支增补与保留 (Added & Preserved)
- **补回首页「已购」图标入口**：在 `PickerHomeFragment.setUpPaidRelateElementVisibility` 作用域内通过 `ThreadLocal` 临时放行 `utils.s.C()` 与 `MamlConfigUtil`，挂接至上游「解锁手机版小部件」开关下，零全局副作用。
- **清理旧实验性重复开关**：移除旧 `HOME_PAID_WIDGET_UNLOCK`，统一接入上游 `HOME_PHONE_WIDGETS_ENABLED`。
- **完整保留本分支跨模块保守性修复**：平行视界 `Math.clamp` 参数修正、系统光标监听防 GC 与预设配色隔离、右键菜单复用弹窗与位图释放、文件管理器 Shift 多选与遮罩分离、`XposedEntry` 系统进程守卫与热重载、`StylusSystemHooks` 同步恢复、`HyperViewScaleHooks` `ClassLoader`、`CaptionHooks` 图标着色前 `mutate()`、设置项 `0dp` 保护等。

#### 升级与验证说明 (Upgrade & Verification)
- 可直接从 `1.3.2-Firefly` 覆盖升级（`versionCode = 10040`）。
- 本地 Gradle 验证通过（`testDebugUnitTest compileDebugKotlin compileDebugJavaWithJavac`）：**99/99 单元测试全部通过**，零编译错误。

### English

#### Upstream Sync (`1.3.3`)
- **Official Phone Widgets Unlock**: Independent "Widgets" card and `HOME_PHONE_WIDGETS_ENABLED` toggle; uses a phone single-column recommend layout (capped at `344dp`), adds the "Fun" diamond entry, and emulates `phoneModel`/`phoneDevice` for phone widget feeds.
- **Fixed Paid Widget Detail Error `32007`**: Forces `MamlConfigUtil` static Boolean (`supportPay`) when phone widgets are enabled.
- **Unified Bottom Sheet for Replace / Edit**: Forces `AnchorBottomSheetBehavior` back to bottom-sheet mode on wide screens with tight content height, collapsed `350dp` preview container, and autodensity compensation.
- **Purchase Crash Fallback**: Catches `ActivityNotFoundException` when launching `miui.thememanager.BuyWidget` on tablets and shows an `AlertDialog`; adds a `GlassDialog` notice in settings.
- **Desktop Native & Dock Enhancements** (`home_unlock.cpp`, switched to `c++_static`): Splits phone widget and shortcut adaptations, applies `4x1`/`2x1` desktop ratios and rounded corners with `inotify` auto-patching; adds a top-level "System Desktop" entry for Dock recent apps count (`0..10`) and full-width square Windows-style workstation taskbar.
- **Other Fixes**: Screen-coordinate positioning for `AppMenuHooks`/`GlassMenuOverlay` (split-screen/parallel window & `parent=null` safe); skips hover/press masks in `PickMainNavigatorActivity` and adds hot-reload reset in `FileManagerHooks`.

#### Added & Preserved
- **Restored Home "Purchased" Icon Entry**: Temporarily overrides `utils.s.C()` via a `ThreadLocal` inside `PickerHomeFragment.setUpPaidRelateElementVisibility` (and calls `forceSupportPaidWidget`), gated by upstream's `homePhoneWidgetsEnabled()` with zero global side effects.
- **Removed Obsolete Duplicate Toggle**: Dropped old experimental `HOME_PAID_WIDGET_UNLOCK` in favor of upstream `HOME_PHONE_WIDGETS_ENABLED`.
- **Preserved Fork Conservative Fixes**: All cross-module bug fixes remain intact (`EmbeddingRatioHooks`, `CursorHooks`/`CursorPage`/`CursorState`, `AppMenuHooks`/`GlassMenuOverlay`, `FileManagerHooks`, `XposedEntry`, `StylusSystemHooks`, `HyperViewScaleHooks`, `CaptionHooks`, `App.kt` `0dp` preservation, bilingual docs, and persistent CI releases).

#### Upgrade & Verification
- Installs cleanly in-place over `1.3.2-Firefly` (`versionCode = 10040`).
- Verified via Gradle (`testDebugUnitTest compileDebugKotlin compileDebugJavaWithJavac`): **99/99 unit tests passed**, zero compile errors.

---

## [1.3.2-Firefly] - 2026-12-26

> Based on upstream `1.3.2` (`0918854`) · Asset: **`FancyPad-1.3.2-Firefly.apk`** · `versionCode = 10039`  
> 基于上游 `1.3.2`（`0918854`） · 产物：**`FancyPad-1.3.2-Firefly.apk`** · `versionCode = 10039`

### 中文

#### 同步上游 (Upstream Sync)
- **已合入上游 PR #2**（`eb9d43c`）：智能助理设置项总开关门控与平板小部件选择器错位/放大修复已合并至上游 `SkyShadowHero/FancyXiaoAiType`。
- **随手写与连接键盘工具栏冲突修复**（上游 `1.3.2` / `0918854`）：
  - 通过 `WindowManagerImpl.addView` 与 `WindowManagerGlobal.mViews` 按窗口类型兜底捕获并隐藏输入法附加窗口，不再依赖旧混淆类名 `w2.p`；
  - 移除「显示笔迹」（`STYLUS_INK_ENABLED`）与「显示操作工具栏」（`STYLUS_TOOLBAR_ENABLED`）子开关，随手写主开关开启时始终启用；
  - 更新书写手势描述以覆盖当前全部五类笔势（圈选 / 划掉 / 尖角 / 折线 / 短竖线）。

#### 新增 (Added)
- **解锁手机付费 / 趣味小部件（实验性，默认关闭）**：在「负一屏」设置页新增独立开关，仅在 `com.miui.personalassistant` 进程内生效：
  - 通过 `ThreadLocal` 限定 `utils.s.C()` 作用域（仅限 `MamlConfigUtil.a()` 与 `PickerHomeFragment.setUpPaidRelateElementVisibility()`），不修改全局系统属性，不影响平板控制中心、壁纸与桌面小部件尺寸；
  - 仅在选择器激活时将请求参数 `terminal` 重写为 `"phone"`，并直接走 `DefaultDisplayTransformer` 转换以避免 `GridDisplayTransformer` 原地修改 `cardType`；
  - 说明：免费及已购买的手机 MAML 小部件可直接添加到平板桌面；新购买流程仍取决于平板端主题商店是否提供 `BuyWidget` 页面。
- **固定 Release 签名与自动化发布**：GitHub Actions 使用固定签名密钥，后续版本均可直接覆盖更新；发布流水线自动运行单元测试、编译 Release APK 并从 `CHANGELOG.md` 提取完整中英文更新日志。
- **纯逻辑抽离与单元测试**：新增 `AppVaultLogic` 与 `AppVaultLogicTest`、`PrefKeysContractTest` 等 JVM 单元测试（共 96 项全部通过）。

#### 修复 (Fixed)
- **平板小部件选择器基础适配与 `25.41.97.00` 兼容**：
  - 通过 `Activity.attachBaseContext` / `onConfigurationChanged` 将 `sw854dp` 等落入 `sw845dp` 非平板资源桶的平板规范化至 `sw761dp`；
  - 夹紧 `DensityScaleUtil#b(float)` 缩放系数，避免选择器内容超出物理屏幕；
  - 适配 `BottomSheetBehavior` 宽屏宽度与编辑页半高预览缩减，增加选择器活跃状态与 Span 隔离；
  - 动态解析个人助理 `25.41.97.00` 混淆变更（`CardSpanUtil`、`DragStackController`、`MamlEditFragment`、`DragHelper` `o9.b`）。
- **左侧导航栏、搜索界面与右侧筛选栏排版对齐**：
  - 消除 `picker_split_region` 导致的左侧导航右偏空白，对称居中并收紧左侧搜索框（高度 `36dp`、图标 `18dp`、字号 `14sp`）；
  - 禁止平板推荐页底部重复追加手机端应用列表（`PickerMainViewModel.shouldLoadAppList()`）；
  - 对齐 `SearchLayout` 顶部搜索栏与左侧导航栏搜索框及右侧标题栏垂直居中；
  - 统一搜索结果（`SearchFilterCard`、`SearchHeaderCard`、`LargeScreenAppOrSuitSearchDelegate`、`MoreCard`、`SearchDividerCard`）与搜索中心（`PickerSearchCenterAdapter` 标题、热词列表、分割线）的对称边距、行高（`58dp`）、图标尺寸（`34dp`）与标题字号（`15sp` / `14sp`），缓解套装名称过早截断；
  - 修复 `FilterLayout.b()` 将宽度写死为单列 `246dp` 导致「全部尺寸 / 付费 + 免费 / 全部类型」被挤压截断的问题：横屏扩展至双列宽度并居中显示，竖屏扩展至 `360dp`（受父容器夹紧）。
- **双列卡片布局、顶部四按钮、功能分类与预览图比例**：
  - 修正 `DoubleColumnCard`（`r8.s.o`）平板水平外边距、补全 `FULL_ROW_PAD_VIEW_TYPES` 整行跨度集合；
  - 将「全部应用」「功能分类」「系统工具」「趣味装扮」（`DiamondGridCard` / `r8.p`，`viewType = 36`）排成齐平的一行（按资源 ID 解析子视图并设置 `ellipsize = END`），并保持 `os4_home_page` 确保四按钮完整显示与「功能分类」正常打开；
  - 修复 `NestedSmallWidgetDelegate`、`SmallWidgetCard`、`NestedBigWidgetDelegate`、`BigWidgetDelegate`、`BannerGroupCard`（`banner_top` / `banner_bottom` 重叠）与 `BigBannerCard` 在平板缺少 `sw761dp` 覆盖时的重叠与放大问题；
  - 全面修正 `CardSizeProvider.a` 在列表、网格与编辑弹窗下 `4x1`、`4x4(编辑)`、`1x2`、`2x1`、`2x3`、`1x1` 的预览比例与拉伸问题。
- **负一屏设置项门控与跨模块保守性修复**：
  - 统一 `HookPrefs` 中 `home*` 偏好的 `homeUnlockEnabled` 总开关门控，修复 `RemoteConfig.onServiceBind` 补写队列顺序并新增 `refreshAppVault` 低频自愈刷新；
  - 修复平行视界分栏 `EmbeddingRatioHooks` 中 `Math.clamp` 参数反转崩溃；
  - 修复文件管理器 `FileManagerHooks` Shift 区间多选、悬停/按下遮罩缓存冲突与偏好重读门控；
  - 修复右键菜单 `AppMenuHooks` / `GlassMenuOverlay` 复用弹窗不可见、`preHide` 门控、焦点恢复与位图泄漏；
  - 修复系统光标 `CursorHooks` / `CursorPage` / `CursorState` 监听器 GC 回收、预设配色覆盖、`uploadRaw` 误报成功与标签同步；
  - 修复 `XposedEntry` 系统进程守卫与热重载漏装、`StylusSystemHooks` `InputMethodInfo` 同步恢复、`HyperViewScaleHooks` `ClassLoader` 与 `CaptionHooks` 图标着色前 `mutate()`。

#### 升级与验证说明 (Upgrade & Verification)
- 若从早期随机签名的测试包升级，请先卸载旧版再安装；从 `1.3.1-Cyrene` / `1.3.1-Firefly` 固定签名包升级可直接覆盖安装。
- 本地 Gradle 验证通过（`testDebugUnitTest compileDebugKotlin compileDebugJavaWithJavac`）：**96/96 单元测试通过**，零编译错误。
- 已在小米平板（HyperOS 4.0，个人助理 `25.41.97.00`）实机验证。

---

### English

#### Upstream Sync
- **Upstream PR #2 Merged** (`eb9d43c`): Negative Screen master-switch gating and tablet widget picker layout/scaling fixes have been merged into `SkyShadowHero/FancyXiaoAiType`.
- **Stylus & Physical Keyboard Toolbar Fix** (upstream `1.3.2` / `0918854`):
  - Hooks `WindowManagerImpl.addView` and scans `WindowManagerGlobal.mViews` by window type to hide extra IME windows regardless of obfuscated class names (no longer relying on `w2.p`);
  - Removed `STYLUS_INK_ENABLED` and `STYLUS_TOOLBAR_ENABLED` toggles; ink and toolbar are now always enabled when the stylus master switch is on;
  - Updated gesture descriptions to cover all five supported gestures.

#### Added
- **Unlock Phone Paid / Fun MAML Widgets (Experimental, Off by Default)**: Added a dedicated toggle scoped strictly inside `com.miui.personalassistant`:
  - Uses a `ThreadLocal` guard on `utils.s.C()` limited to `MamlConfigUtil.a()` and `PickerHomeFragment.setUpPaidRelateElementVisibility()`, with zero global system property spoofing (Control Center, wallpaper, and desktop sizing remain untouched);
  - Rewrites `terminal` to `"phone"` only during active picker sessions and routes directly through `DefaultDisplayTransformer` so `GridDisplayTransformer` does not mutate `cardType` in-place;
  - Note: Free and already-purchased phone MAML widgets can be added directly to the tablet desktop; initiating new purchases still depends on whether tablet ThemeManager includes `BuyWidget`.
- **Persistent Release Signing & Automated CI**: Configured a persistent signing keystore in GitHub Actions so subsequent releases update cleanly in-place. APKs are now named `FancyPad-<versionName>.apk` (without the `100xx` suffix), while internal `versionCode` remains monotonically increasing.
- **Pure Logic Extraction & Unit Tests**: Added `AppVaultLogic`, `AppVaultLogicTest`, and `PrefKeysContractTest` (96/96 JVM unit tests passing).

#### Fixed
- **Tablet Widget Picker Base Adaptation & `25.41.97.00` Compatibility**:
  - Normalized tablet `smallestScreenWidthDp` hole buckets (e.g., `sw854dp` falling into `sw845dp`) to `sw761dp` in `Activity.attachBaseContext` / `onConfigurationChanged`;
  - Clamped `DensityScaleUtil#b(float)` so picker layouts remain within physical screen bounds;
  - Adapted `BottomSheetBehavior` widths, half-height edit previews, active picker span isolation, and dynamic resolution for renamed `25.41.97.00` targets (`CardSpanUtil`, `DragStackController`, `MamlEditFragment`, `DragHelper` `o9.b`).
- **Left Nav, Search UI & Right-Pane Filter Bar Alignment**:
  - Collapsed `picker_split_region` to center the left navigation pane symmetrically and compacted its search bar (`36dp` height, `18dp` icon, `14sp` text);
  - Disabled the duplicate phone app list appended at the bottom of the tablet picker (`PickerMainViewModel.shouldLoadAppList()`);
  - Aligned `SearchLayout` top search bar with the left nav search bar and vertically centered it with the right-pane title;
  - Normalized symmetric margins, row height (`58dp`), icon size (`34dp`), and title sizes (`15sp` / `14sp`) across Search Result (`SearchFilterCard`, `SearchHeaderCard`, `LargeScreenAppOrSuitSearchDelegate`, `MoreCard`, `SearchDividerCard`) and Search Center (`PickerSearchCenterAdapter`);
  - Fixed `FilterLayout.b()` clamping width to a single column (`246dp` on `sw761dp`), preventing "All Sizes / Paid + Free / All Types" truncation: expands to centered 2-column width in landscape and `360dp` (clamped by parent) in portrait.
- **Double-Column Grid, Top 4 Buttons, Category Filter & Preview Aspect Ratios**:
  - Zeroed `DoubleColumnCard` (`r8.s.o`) horizontal margins and updated `FULL_ROW_PAD_VIEW_TYPES`;
  - Placed the top 4 buttons (`DiamondGridCard` / `r8.p`, `viewType = 36`) in one flush-aligned row with `ellipsize = END`, keeping `os4_home_page` so all 4 buttons appear and "Categories" loads cleanly;
  - Fixed overlap and oversized dimensions across `NestedSmallWidgetDelegate`, `SmallWidgetCard`, `NestedBigWidgetDelegate`, `BigWidgetDelegate`, `BannerGroupCard`, and `BigBannerCard`;
  - Normalized `CardSizeProvider.a` proportions for `4x1`, `4x4 (edit)`, `1x2`, `2x1`, `2x3`, and `1x1` across grid, list, and detail popups.
- **Negative Screen Pref Gating & Conservative Cross-Module Fixes**:
  - Gated all `home*` getters in `HookPrefs` under `homeUnlockEnabled`, fixed `RemoteConfig.onServiceBind` replay order, and added `refreshAppVault` low-frequency refresh;
  - Fixed inverted `Math.clamp` crash in `EmbeddingRatioHooks`;
  - Fixed Shift range selection, mask cache collision, and preference gating in `FileManagerHooks`;
  - Fixed reused `PopupWindow` invisibility, `preHide` gating, focus restoration, and bitmap leaks in `AppMenuHooks` / `GlassMenuOverlay`;
  - Fixed cursor prefs listener GC loss, preset color overwrite, `uploadRaw` false success, and label sync in `CursorHooks` / `CursorPage` / `CursorState`;
  - Added `ProcessNames.isSystemProcess` guard and hot-reload resets in `XposedEntry`, `synchronized`/`finally` restoration in `StylusSystemHooks`, `ourLoader` fix in `HyperViewScaleHooks`, and `.mutate()` before tinting in `CaptionHooks`.

#### Upgrade & Verification
- Upgrading from early randomly signed builds requires one uninstall; upgrading from signed `1.3.1-Cyrene` / `1.3.1-Firefly` installs cleanly in-place.
- Verified via Gradle (`testDebugUnitTest compileDebugKotlin compileDebugJavaWithJavac`): **96/96 unit tests passed**, zero compile errors.
- Verified live on Xiaomi Pad (HyperOS 4.0, Personal Assistant `25.41.97.00`).

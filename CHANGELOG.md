# 更新日志 / Changelog

All notable changes to **FancyPad (`Hyacine0336/FancyXiaoAiType`)** are documented in this file.  
本文件记录 **FancyPad（`Hyacine0336/FancyXiaoAiType`）** 分支的所有重要变更。

- Format: [Keep a Changelog](https://keepachangelog.com/en/1.1.0/)
- Versioning / 版本命名规则：`<上游版本号>-<崩铁角色英文名>`（`<upstream-version>-<Honkai: Star Rail character English name>`），例如 `1.3.1-Firefly`；APK `versionCode` 保持单调递增（当前为 `10038`），以便直接覆盖更新。

---

## [1.3.1-Firefly] - 2026-12-25

> Based on upstream `1.3.0` (`versionCode = 10038`).  
> 基于上游 `1.3.0` 版本（`versionCode = 10038`）。

### 中文

#### 修复 (Fixed)
- **搜索界面排版对齐与右侧筛选栏截断修复**：
  - 对齐 `SearchLayout` 顶部搜索栏与左侧导航栏搜索框（高度 `36dp`、图标 `18dp`、取消按钮 `36dp`、字号 `14sp`、对称水平边距 `18dp`），并按标题栏高度垂直居中，消除偏高与过大问题；
  - 统一左侧搜索结果（`SearchFilterCard`、`SearchHeaderCard`、`LargeScreenAppOrSuitSearchDelegate`、`MoreCard`、`SearchDividerCard`）及搜索中心（`PickerSearchCenterAdapter` 标题、热词列表、分割线）的对称水平边距、行高（`58dp`）、图标尺寸（`34dp`）与标题字号（`15sp` / `14sp`），缓解套装名称过早截断；
  - 修复 `FilterLayout.b()` 在平板 `sw761dp` 上将宽度写死为单列 `246dp` 导致「全部尺寸 / 付费 + 免费 / 全部类型」被挤压截断的问题：横屏扩展至双列宽度并居中显示，竖屏扩展至 `360dp`（受父容器夹紧）。
- **右侧顶部四按钮恢复与「功能分类」正常打开**：
  - 回退 `10036` 中导致「系统工具」「趣味装扮」缺失及「功能分类」跳转到 `category_page_fold` 卡住加载的 `home_page_fold` / `terminal = "fold"` 改写，恢复 `os4_home_page` + `terminal = "phone"`；
  - 移除 `10035` 中误伤合并缓冲区的 `2x1` 阻止合并 Hook（该 Hook 会导致未配对卡片在 `DefaultDisplayTransformer` 中被丢弃）；
  - 将「全部应用」「功能分类」「系统工具」「趣味装扮」（`DiamondGridCard` / `r8.p`，`viewType = 36`）移出整行跨度集合，改为按资源 ID 解析子视图并适配单列宽度、紧凑高度、图标字号与 `ellipsize = END`，排成齐平的一行。
- **「功能分类」与嵌套 / 横幅卡片重叠错位及缩放异常**：
  - 修复 `NestedSmallWidgetDelegate`（`mf.a.a`）、`SmallWidgetCard`（`r8.t0.t` 嵌套 dimen 映射与 `add_widget_container` 宽度夹紧）、`NestedBigWidgetDelegate`（`s8.g` 缓存 `x`/`y` 字段）、`BigWidgetDelegate`（`s8.d` 标题 `maxWidth`，含 `-1` 分支）在平板缺少 `sw761dp` 覆盖时回退到放大尺寸的问题；
  - 加固上述反射调用（拆分独立 `runCatching`、继承链字段/方法查找并设置 `isAccessible = true`、补全错误日志）；
  - 修复 `BannerGroupCard`（`r8.j`）上下横幅高度均为 `112dp` 导致的完全重叠，收紧为比例高度（约 `42dp`）；
  - 修复 `BigBannerCard`（`r8.m`）预览图高度超出 `sw761dp` 内部横幅与比例上限的问题。
- **小部件预览比例与拖拽 Span 修正**：
  - 移除 `CardSizeProvider.a` 中仅对 `!isGrid` 生效的限制，全面修正 `isGrid = true` / `false` 及 `isEdit = true` 弹窗下 `4x1`、`4x4(编辑)`、`1x2`、`2x1`、`2x3`、`1x1` 的异常放大与比例拉伸；
  - 动态解析个人助理 `25.41.97.00` 重命名后的 `DragHelper`（`o9.b`，同时校验 `parameterTypes[4] == Int`），恢复拖拽添加到负一屏时的 Span 还原。

### English

#### Fixed
- **Search UI Alignment & Right-Pane Filter Bar Truncation Fix**:
  - Aligned `SearchLayout` top search bar with the left nav search bar (`36dp` height, `18dp` icons, `36dp` cancel button, `14sp` text, symmetric `18dp` horizontal margins) and vertically centered it with the right-pane action bar title;
  - Normalized asymmetric horizontal margins, row height (`58dp`), icon size (`34dp`), and title sizes (`15sp` / `14sp`) across Search Result (`SearchFilterCard`, `SearchHeaderCard`, `LargeScreenAppOrSuitSearchDelegate`, `MoreCard`, `SearchDividerCard`) and Search Center (`PickerSearchCenterAdapter` headers, hot-word flexboxes, dividers) to match the aligned navigation pane and reduce early suit-name truncation;
  - Fixed `FilterLayout.b()` clamping width to a single column (`246dp` on `sw761dp`), which crushed "All Sizes / Paid + Free / All Types" pills: expanded to full 2-column width centered in landscape and `360dp` (clamped by parent) in portrait.
- **Restored Top 4 Buttons & Fixed Category Filter Loading**:
  - Reverted the `10036` `home_page_fold` / `terminal = "fold"` rewrite that dropped "System Tools" / "Fun" and sent "Categories" to `category_page_fold` (causing infinite loading due to `pageId` mismatch); restored `os4_home_page` + `terminal = "phone"`;
  - Removed the `2x1` merge-blocking hook that caused `DefaultDisplayTransformer` to drop unpaired buffered cards;
  - Removed `viewType = 36` (`DiamondGridCard` / `r8.p`) from `FULL_ROW_PAD_VIEW_TYPES` and resolved cell/spacer/icon/text views by ID and type (with `ellipsize = END`) so all 4 buttons sit in one flush-aligned horizontal row.
- **Category Filter & Nested / Banner Card Overlap and Scaling**:
  - Fixed oversized nested dimensions falling back from missing `sw761dp` overrides across `NestedSmallWidgetDelegate` (`mf.a.a`), `SmallWidgetCard` (`r8.t0.t` remap + `add_widget_container` width clamp), `NestedBigWidgetDelegate` (`s8.g` cached `x`/`y` fields), and `BigWidgetDelegate` (`s8.d` `TextView.maxWidth`, including `-1`);
  - Hardened reflection helpers (separate `runCatching` blocks, hierarchy lookup with `isAccessible = true`, explicit failure logging);
  - Fixed `BannerGroupCard` (`r8.j`) `banner_top` / `banner_bottom` 100% overlap by clamping each item height to ~`42dp`;
  - Clamped `BigBannerCard` (`r8.m`) preview height to the minimum of tablet inner banner height and proportional height.
- **Widget Preview Proportions & Drag Span Resolution**:
  - Removed the `!isGrid` gate on `CardSizeProvider.a` so `4x1`, `4x4 (edit)`, `1x2`, `2x1`, `2x3`, and `1x1` proportions are normalized across grid cards, list cards, and detail popups;
  - Resolved the renamed `DragHelper` (`o9.b` in PA `25.41.97.00`, verifying `parameterTypes[4] == Int`) dynamically so dragging widgets to the negative screen restores accurate spans.

---

## [1.3.1-Cyrene] - 2026-12-25

> Based on upstream `1.3.0` (`versionCode = 10035`).  
> 基于上游 `1.3.0` 版本（`versionCode = 10035`）。

### 中文

#### 新增 (Added)
- **解锁手机付费 / 趣味小部件（实验性，默认关闭）**：在「负一屏」设置页新增独立开关。开启后仅在 `com.miui.personalassistant` 进程内解锁手机端付费/趣味 MAML 小部件入口与已购清单图标：
  - 通过 `ThreadLocal` 限定 `utils.s.C()` 作用域，仅在 `MamlConfigUtil.a()` 与 `PickerHomeFragment.setUpPaidRelateElementVisibility()` 期间生效，不修改全局系统属性，不影响平板控制中心、壁纸与桌面小部件尺寸；
  - 将智能助理网络请求中的 `terminal` 重写为 `"phone"`（仅在选择界面激活时生效），并在 `DisplayCardConverterManager` 开启时直接走 `DefaultDisplayTransformer` 转换，避免 `GridDisplayTransformer` 原地修改 `cardType` 导致右侧内容加载失败；
  - 在平板双列网格中让 `viewType == 1002 / 36 / 38` 的标题与横幅卡片占满整行；
  - 禁用平板端右侧推荐页底部重复追加的手机端应用列表（`PickerMainViewModel.shouldLoadAppList()`）；
  - 说明：免费及已购买的手机 MAML 小部件可直接添加到平板桌面；新购买流程仍取决于平板端主题商店是否提供 `BuyWidget` 页面。
- **固定 Release 签名**：为 GitHub Actions 配置固定签名密钥（Secrets），避免每次构建使用随机临时 debug 签名导致无法覆盖更新。从早期随机签名包升级时需卸载重装一次，后续版本均可直接覆盖更新。
- **工程化与自动化发布**：
  - 抽离 `AppVaultLogic` 纯逻辑并补充 JVM 单元测试（`AppVaultLogicTest`、`PrefKeysContractTest`）；
  - 新增 GitHub Actions 远端编译与 Release 发布工作流（`.github/workflows/release.yml`），自动运行单测、编译 Release APK 并从 `CHANGELOG.md` 提取中英文更新日志。

#### 优化与变更 (Changed)
- **重构 `AppVaultHooks`**：增加选择器活跃状态跟踪与 span 隔离、基于短边比例的网格计算、幂等半高预览调整以及 Hook 安装汇总日志。
- **适配个人助理 `25.41.97.00` 混淆变更**：补充 `CardSpanUtil`（`picker.util.g`）、`DragStackController`（`homepage.cell.drag.x`）、`MamlEditFragment`（`F(String)`）与 `BottomSheetBehavior` 宽高字段动态解析。

#### 修复 (Fixed)
- **平板小部件选择器错位与放大**：
  - 通过 `Activity.attachBaseContext` 与 `onConfigurationChanged` 将落入 `sw845dp` 等非平板资源桶的平板 `smallestScreenWidthDp`（如 `sw854dp`）规范化至 `sw761dp`；
  - 夹紧 `DensityScaleUtil#b(float)` 的缩放系数，防止选择器内容超出物理屏幕；
  - 修复平板 `sw679dp+` 资源桶下左侧搜索栏 `topMargin` 仅 `4dp` 导致过于靠上的问题，并消除 `picker_split_region` 导致的左侧导航栏右偏空白，使导航栏与搜索栏在左侧列对称居中并收紧搜索栏尺寸（高度 `36dp`、图标 `18dp`、字号 `14sp`）；
  - 修复平板右侧添加小部件界面重叠错位与拉伸变形：`DoubleColumnCard`（`r8.s.o`）在平板端水平外边距清零、阻止 `2x1`（`originStyle = 6`）误并入双列半宽槽位并提升为整列卡片、补全分割线 `viewType = 35` 等整行跨度，并修正 `4x1` / `2x3` / `SuitCard` / `SmallBannerCard` 预览图比例与宽度。
- **负一屏设置项门控与同步**：统一 `HookPrefs` 中 `home*` 偏好的总开关门控，修复 `RemoteConfig` 服务绑定重放写入队列的 Bug，修正 `DesktopPage` 与 `HomePage` 状态同步。
- **平行视界分栏 (`EmbeddingRatioHooks`)**：修复 `Math.clamp(max, min, pos)` 参数顺序写反的问题，防止分隔线拖至下限以下时触发 `IllegalArgumentException` 崩溃。
- **文件管理器 (`FileManagerHooks`)**：
  - 修复 `itemViewAt` 反射调用不存在的 `getItemView()` 的问题，改为读取 `ViewHolder.itemView` 字段以恢复 Shift 区间多选；
  - 拆分悬停遮罩与按下遮罩缓存（`learnedMask` / `learnedPressMask`），避免按下取色被悬停缓存覆盖；
  - `showContextMenu` 重读偏好后重新检查总开关与右键开关状态。
- **右键菜单 (`AppMenuHooks` / `GlassMenuOverlay`)**：
  - 修复复用 `PopupWindow` 第二次打开时因 `presentedPopups` 未清理导致永久不可见的问题；
  - 将 `preHide` 透明化限制在总开关开启且命中白名单时执行；
  - 在回退路径与 `onHostPopupDismissed` 中补齐 `content.alpha = 1f` 与输入焦点恢复；
  - 修复 `PixelCopy` 失败/异常及覆盖层销毁时的位图与引用泄漏。
- **系统光标 (`CursorHooks` / `CursorPage` / `CursorState`)**：
  - 使用强引用字段持有 `OnSharedPreferenceChangeListener` 防止被 GC 回收，并补齐 `cursor_enabled` 变更触发重载；
  - 切换 AOSP / GoogleDot 等预设时载入对应预设自身的配色，避免上一个主题的颜色覆盖新主题；
  - 修复 `uploadRaw` 在 `openRemoteFile` 返回 `null` 时误报成功的问题；
  - 删除或清空主题时同步更新 `CURSOR_THEME_LABELS`。
- **系统进程与热重载 (`XposedEntry` / `StylusSystemHooks` / `HyperViewScaleHooks` / `CaptionHooks`)**：
  - 在 `Target.SYSTEM_PACKAGE` 分支补充 `ProcessNames.isSystemProcess(processName)` 守卫，消除 `com.android.systemui` 加载 `miuix.jar` 时误装系统 Hook 导致的报错与重试；
  - 热重载路径补齐 `system_hyper_view_scale` 重装以及 `cursorHooks`、`fileManagerHooks` 的 `resetInstalled()`；
  - `StylusSystemHooks.hookInputMethodInfoParcel` 改为加锁并在 `finally` 中恢复原值，避免永久修改 `system_server` 中的 `InputMethodInfo` 单例；
  - `HyperViewScaleHooks.backgroundHandler` 改用 `ourLoader` 加载 `HyperViewBackgroundThread`；
  - `CaptionHooks.addForceCloseButton` 在着色前增加非空判断并调用 `mutate()`，避免污染系统共享关闭图标资源。
- **设置页与偏好读取 (`HookPrefs` / `App` / `ConfigLoader` / `HomePage` / `AppShell`)**：
  - `HookPrefs.stylusWhitelist` 受 `stylusEnabled` 总开关门控；
  - 修复 `gapLand` / `gapPort` / `cornerDp` 设为 `0dp` 后重启/重载被重置为默认值的问题；
  - 仅在 `RemoteConfig.prefs()` 实际读回后才将 `uiState.loaded` / `cursorState.bound` 置为 `true`；
  - 修正首页 `AppScope` 状态判定（`Caption`、`Ime`、`Parallel`、`AppMenu`）及 `AppShell` 尺寸过大提示的总开关门控。

### English

#### Added
- **Unlock Phone Paid / Fun MAML Widgets (Experimental, Off by Default)**: Added a dedicated toggle under Negative Screen settings scoped strictly to `com.miui.personalassistant`:
  - Uses a `ThreadLocal` guard on `utils.s.C()` limited to `MamlConfigUtil.a()` and `PickerHomeFragment.setUpPaidRelateElementVisibility()`, with zero global system property spoofing (Control Center, wallpaper, and desktop widget sizing remain untouched);
  - Rewrites `terminal` to `"phone"` in `CommonParamsUtil` (scoped to active picker sessions) and routes directly through `DefaultDisplayTransformer` in `DisplayCardConverterManager` so `GridDisplayTransformer` does not mutate `cardType` in-place;
  - Makes section headers and phone banner cards (`viewType == 1002 / 36 / 38`) span the full row in the 2-column tablet picker grid;
  - Disables the duplicate phone app list appended at the bottom of the tablet picker (`PickerMainViewModel.shouldLoadAppList()`);
  - Note: Free and already-purchased phone MAML widgets can be added directly to the tablet desktop; initiating new purchases still requires phone ThemeManager if tablet ThemeManager lacks `BuyWidget`.
- **Persistent Release Signing**: Configured a persistent signing keystore via GitHub Actions Secrets so subsequent releases share the same signature for seamless in-place updates (upgrading from earlier randomly signed debug builds requires one uninstall).
- **Testing & Automated Release Pipeline**:
  - Extracted pure JVM logic (`AppVaultLogic`) with unit tests (`AppVaultLogicTest`, `PrefKeysContractTest`);
  - Added GitHub Actions workflow (`.github/workflows/release.yml`) to run unit tests, build the release APK, and publish GitHub Releases with bilingual notes extracted from `CHANGELOG.md`.

#### Changed
- **Refactored `AppVaultHooks`**: Added active picker tracking with span isolation, short-edge grid calculation, idempotent half-preview resizing, and diagnostic install summary logs.
- **Personal Assistant `25.41.97.00` Compatibility**: Added version-resilient resolution for renamed obfuscated targets (`CardSpanUtil`, `DragStackController`, `MamlEditFragment`, and `BottomSheetBehavior`).

#### Fixed
- **Tablet Widget Picker Misalignment & Overscaling**:
  - Normalized tablet `smallestScreenWidthDp` hole buckets (such as `sw854dp` falling into `sw845dp`) to `sw761dp` in `Activity.attachBaseContext` and `onConfigurationChanged`;
  - Clamped `DensityScaleUtil#b(float)` scale factor so picker layouts stay within physical screen bounds;
  - Fixed the left navigation search bar sitting too high in `sw679dp+` buckets (`topMargin = 4dp`), collapsed `picker_split_region` so the left navigation pane centers symmetrically in its column, and compacted the search bar (`36dp` height, `18dp` icon, `14sp` text);
  - Fixed right-pane overlap, misalignment, and aspect-ratio stretching on tablets: zeroed `DoubleColumnCard` (`r8.s.o`) horizontal margins, prevented `2x1` (`originStyle = 6`) widgets from merging into half-width double-column slots (promoting them to full-column cards), added divider `viewType = 35` and other full-width types to `PagingSpanSizeLookup`, and normalized stretched `4x1` / `2x3` / `SuitCard` / `SmallBannerCard` preview dimensions.
- **Negative Screen Pref Gating & Sync**: Gated all `home*` getters in `HookPrefs` under `homeUnlockEnabled`, fixed `RemoteConfig` pending-write replay on bind, and synced `DesktopPage` / `HomePage` scope state.
- **Parallel Split Ratio (`EmbeddingRatioHooks`)**: Fixed inverted `Math.clamp(max, min, pos)` arguments to prevent `IllegalArgumentException` when dragging the divider below minimum.
- **File Manager (`FileManagerHooks`)**:
  - Fixed `itemViewAt` calling nonexistent `getItemView()`, reading `ViewHolder.itemView` instead to restore Shift range selection;
  - Separated pressed and hover mask caches (`learnedMask` / `learnedPressMask`);
  - Re-checked `fileManagerEnabled` and `fileManagerRightClick` immediately after `HookPrefs.rebind` in `showContextMenu`.
- **Context Menu (`AppMenuHooks` / `GlassMenuOverlay`)**:
  - Fixed reused `PopupWindow` becoming permanently invisible on subsequent opens by clearing `presentedPopups` / `presentingPopups` on dismiss;
  - Gated `preHide` transparency on `appMenuEnabled` and allowlist checks;
  - Restored `content.alpha = 1f` and input focus on fallback paths and dismiss;
  - Recycled `Bitmap` on `PixelCopy` failures and cleared `backdrop` / `entries` / `dismissListener` in `GlassMenuOverlay.destroy()`.
- **System Cursor (`CursorHooks` / `CursorPage` / `CursorState`)**:
  - Retained a strong reference to `OnSharedPreferenceChangeListener` to prevent GC loss and included `cursor_enabled` in its reload filter;
  - Added `selectPreset()` so switching between AOSP and GoogleDot reloads each preset's own saved/default colors;
  - Fixed `uploadRaw` reporting success when `openRemoteFile` returns `null`;
  - Kept `CURSOR_THEME_LABELS` synchronized on theme delete and clear.
- **System Hooks & Hot Reload (`XposedEntry` / `StylusSystemHooks` / `HyperViewScaleHooks` / `CaptionHooks`)**:
  - Guarded `Target.SYSTEM_PACKAGE` with `ProcessNames.isSystemProcess(processName)`, eliminating spurious system hook failures and retries inside `com.android.systemui`;
  - Added `system_hyper_view_scale` reinstall on `SYSTEM_PACKAGE` and `resetInstalled()` calls for `cursorHooks` and `fileManagerHooks` during hot reload;
  - Restored `InputMethodInfo.mSupportsStylusHandwriting` in a `synchronized` `finally` block inside `StylusSystemHooks.hookInputMethodInfoParcel`;
  - Loaded `HyperViewBackgroundThread` with `ourLoader` in `HyperViewScaleHooks`;
  - Added null check and `.mutate()` before tinting the force-close icon in `CaptionHooks`.
- **Settings UI & Prefs (`HookPrefs` / `App` / `ConfigLoader` / `HomePage` / `AppShell`)**:
  - Gated `HookPrefs.stylusWhitelist` under `stylusEnabled`;
  - Fixed `0dp` values for `gapLand`, `gapPort`, and `cornerDp` reverting to defaults on reload;
  - Set `uiState.loaded` / `cursorState.bound` to `true` only after prefs actually load;
  - Corrected `HomePage` `AppScope` status/process matching (`Caption`, `Ime`, `Parallel`, `AppMenu`) and gated `AppShell` oversized dimension warnings under `virtualKbEnabled`.

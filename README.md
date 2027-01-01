# FancyPad (`Hyacine0336/FancyXiaoAiType`)

[中文](#中文) | [English](#english)

> Forked from [SkyShadowHero/FancyXiaoAiType](https://github.com/SkyShadowHero/FancyXiaoAiType) (branch: `fancypad`).  
> 更新日志 / Release Notes: [CHANGELOG.md](./CHANGELOG.md)  
> 版本命名 / Versioning: `<上游版本号>-<崩铁角色英文名>`（e.g. `1.3.3-Firefly`），APK 文件名为 `FancyPad-<versionName>.apk`，`versionCode` 内部单调递增以便直接覆盖更新。

---

## 中文

面向小米平板（HyperOS 4 / Android 15–17）的 LSPosed 综合增强模块，涵盖负一屏与手机版智能助理平板适配、输入法与随手写、系统光标、平行窗口与分栏、一镜到底、小窗控制、文件管理器键鼠适配、玻璃右键菜单、带壳截图与批量应用工具。

### 本分支改动与增补

相对上游版本，本分支（`Hyacine0336/FancyXiaoAiType`）主要包含：

1. **手机版智能助理平板适配完善**：
   - 修复平板 `sw854dp` 落入 `sw845dp` 非平板资源桶造成的添加小部件界面错位（规范化至 `sw761dp` 并夹紧 `DensityScaleUtil`）；
   - 对齐左侧导航栏、搜索界面（搜索中心 / 搜索结果）与右侧标题栏，并展宽平板筛选栏防止选项截断；
   - 修正双列卡片边距、顶部四按钮单行齐平、功能分类嵌套/横幅卡片重叠与小部件预览比例；
   - 适配个人助理 `25.41.97.00` 等版本的混淆变更，隔离选择器与桌面/负一屏的 span 逻辑；
   - 修复总开关门控与配置热重载问题（相关修复已合入上游 PR #2）。
2. **同步上游 `1.3.3` 并补回「已购」图标**：
   - 接入上游官方「解锁手机版小部件」（`HOME_PHONE_WIDGETS_ENABLED`）、`AnchorBottomSheetBehavior` 底部 sheet、桌面 native `4x1`/`2x1` 占格圆角、`DockRecentPage`（`0..10`）与工作台 Windows 风格底栏；
   - 在上游「解锁手机版小部件」开关下补回首页右上角「已购」图标入口（`ThreadLocal` 作用域，零全局副作用）。
2. **解锁手机付费 / 趣味小部件（默认关闭，实验性）**：
   - 仅在智能助理进程内按 `ThreadLocal` 作用域解锁，不改全局系统属性，不影响平板控制中心、壁纸与桌面小部件尺寸；
   - 免费及已购手机 MAML 小部件可直接添加到平板桌面（新购买取决于平板主题商店是否含 `BuyWidget` 页面）。
3. **跨模块保守修复**：
   - 修复分栏无级调节 `Math.clamp` 参数反转崩溃、文件管理器 Shift 多选与遮罩缓存冲突、右键菜单复用弹窗不可见与位图泄漏、光标监听被 GC 回收与预设配色覆盖、`system` Hook 误注入 SystemUI、热重载漏装、设置项 `0dp` 重置等问题。
4. **工程化与自动发布**：
   - 抽离 `AppVaultLogic` 纯逻辑并补充 JVM 单元测试；
   - 提供 GitHub Actions 自动测试、编译与 Release 发布流水线，自动从 `CHANGELOG.md` 提取中英文更新日志。

### 功能域

| 域 | 作用域 | 说明 |
|---|---|---|
| 负一屏与智能助理 | `com.miui.home`、`com.miui.personalassistant` | 解锁平板负一屏滑动与设置入口；修复手机版智能助理平板网格、布局与选择器错位；支持堆叠、快捷功能入口与手机付费/趣味小部件解锁 |
| 输入法与随手写 | `com.xiaomi.type`、`system` | 键盘尺寸、圆角、间距、悬浮工具栏与候选窗；触控笔手写识别、笔迹与手势 |
| 光标主题 | `system` | 接管 25 种系统光标，提供预设、改色及 PNG/SVG 导入 |
| 平行窗口动画 | `com.android.systemui` | 调整 Folme、转场合并与跳切行为 |
| 平行视界分栏 | 目标 App | 分隔线松手不吸附，支持自定义拖动比例范围 |
| 一镜到底 | `system`、目标 App | 为小红书、B 站等应用恢复平板端共享元素动画 |
| 小窗控制器 | `com.android.systemui` | 自定义小窗/多分屏顶栏按钮与红色强制关闭动作 |
| 文件管理器键鼠 | `com.android.fileexplorer` | 右键菜单、Shift/Ctrl 多选与鼠标悬浮遮罩 |
| 右键菜单 | 目标 App | 将原生 `PopupWindow` 菜单替换为 Miuix 玻璃外观 |
| 带壳截图 | `com.miui.screenshot` | 为平板截图编辑页补全带壳素材与后盖自定义颜色 |
| 应用工具 | 模块 App（Root） | 批量强制关闭已配置的目标应用 |

### 适用环境

| 项目 | 说明 |
|---|---|
| 已验证设备 | 小米平板 `2410CRP4CC`（`uke`）、`25053RP5CC`（`violin`），HyperOS 4.0 / Android 17（SDK 37） |
| 最低系统 | Android 15（`minSdk 35`） |
| Xposed 框架 | LSPosed（libxposed **API 102**，`minApiVersion=102`） |
| 目标输入法 | 超级小爱输入法 `com.xiaomi.type` |
| 智能助理 | 手机版 `com.miui.personalassistant`（已验证 `25.41.97.00`） |

### 安装

1. 前往 [Releases](https://github.com/Hyacine0336/FancyXiaoAiType/releases) 下载最新 APK 并安装。
2. 在 LSPosed 管理器中启用 **FancyPad**。
3. 按需勾选作用域：
   - 核心：`com.xiaomi.type`、`system`、`com.android.systemui`、`com.miui.securitycore`
   - 负一屏与小部件：`com.miui.home`、`com.miui.personalassistant`
   - 文件管理器 / 截图：`com.android.fileexplorer`、`com.miui.screenshot`
   - 按应用生效（一镜到底 / 分栏无级 / 右键菜单）：手动勾选目标 App 并强停重启该应用
4. 首次启用 `system` / `com.android.systemui` 相关功能需重启一次平板；其余应用仅需强停重启对应进程。

### 本地构建

| 组件 | 版本 |
|---|---|
| JDK | 21+ |
| Gradle / AGP | 9.4.1 / 9.2.1 |
| Kotlin Compose | 2.4.20 |
| Android SDK | `platforms;android-37.2` |
| NDK / CMake | `28.2.13676358` / `4.1.2` |
| Miuix | `0.9.5-beta04` |

```bash
echo "sdk.dir=/path/to/Android/SDK" > local.properties
./gradlew :app:testDebugUnitTest :app:assembleRelease
```

> 推送任意 Git Tag 会自动触发 GitHub Actions 工作流（`.github/workflows/release.yml`）运行单测、构建 APK 并发布 Release。

---

## English

An all-in-one LSPosed module for Xiaomi tablets running HyperOS 4 (Android 15–17), covering Negative Screen & mobile Personal Assistant tablet adaptation, IME & stylus handwriting, system cursor themes, parallel window & stepless split, HyperViewScale animations, freeform caption controls, File Manager keyboard/mouse support, Miuix glass context menus, screenshot device frames, and batch app tools.

### Fork Changes & Additions

Compared to upstream, this fork (`Hyacine0336/FancyXiaoAiType`) adds and fixes:

1. **Mobile Personal Assistant Tablet Adaptation**:
   - Normalized tablet `sw854dp` hole buckets (falling into `sw845dp`) to `sw761dp` and clamped `DensityScaleUtil` to eliminate widget picker misalignment;
   - Aligned the left navigation pane, Search Center / Search Result views, and right-pane action bar, and widened the tablet filter bar to prevent pill truncation;
   - Fixed double-column margins, top 4-button single-row alignment, category/nested/banner card overlap, and widget preview aspect ratios;
   - Added version-resilient resolution for Personal Assistant `25.41.97.00` obfuscated targets and isolated picker spans from negative screen / desktop spans;
   - Fixed master-switch gating and remote preference reload timing (merged upstream in PR #2).
2. **Synced with Upstream `1.3.3` & Restored "Purchased" Icon**:
   - Adopted upstream official phone widgets unlock (`HOME_PHONE_WIDGETS_ENABLED`), bottom-sheet replace/edit popups, desktop native `4x1`/`2x1` ratio & rounded corners, `DockRecentPage` (`0..10`), and Windows-style workstation taskbar;
   - Restored the Picker Home "Purchased" icon entry (`ThreadLocal`-scoped, zero global side effects) under `homePhoneWidgetsEnabled()`.
2. **Unlock Phone Paid / Fun MAML Widgets (Experimental, Off by Default)**:
   - Scoped strictly inside `com.miui.personalassistant` via `ThreadLocal` guards — no global system property spoofing, preserving native tablet Control Center, wallpaper, and desktop sizing;
   - Free and already-purchased phone MAML widgets can be added directly to the tablet desktop (new purchases depend on whether the tablet ThemeManager includes `BuyWidget`).
3. **Conservative Cross-Module Bug Fixes**:
   - Fixed inverted `Math.clamp` crash in stepless split, File Manager Shift range selection & pressed/hover mask cache collision, reused `PopupWindow` invisibility & bitmap leaks in context menus, GC-dropped cursor prefs listener & preset color overwrite, `system` hooks erroneously firing in SystemUI, missing hot-reload resets, and `0dp` settings resetting to defaults.
4. **Testing & Automated Releases**:
   - Extracted pure JVM logic (`AppVaultLogic`) with unit tests;
   - Added a GitHub Actions workflow that runs unit tests, builds the release APK, and publishes GitHub Releases with bilingual notes extracted from `CHANGELOG.md`.

### Feature Domains

| Domain | Scope | Description |
|---|---|---|
| Negative Screen & Personal Assistant | `com.miui.home`, `com.miui.personalassistant` | Unlock tablet negative screen swipe & settings entry; adapt mobile Personal Assistant grid, sheets, and picker; unlock widget stacking, shortcut entry, and phone paid/fun MAML widgets |
| IME & Stylus Handwriting | `com.xiaomi.type`, `system` | Keyboard dimensions, corners, spacing, floating toolbar & candidate window; stylus recognition, ink, and gestures |
| System Cursor Themes | `system` | Replaces 25 system cursor icons with presets, color customization, and PNG/SVG import |
| Parallel Window Animation | `com.android.systemui` | Controls Folme engine, transition merging, and jump-cut behavior |
| Stepless Split Ratio | Target apps | Removes divider snap-back and unlocks customizable split ratio bounds |
| HyperViewScale | `system`, target apps | Restores tablet shared-element transition animations for supported apps |
| Freeform Caption Bar | `com.android.systemui` | Customizes caption bar buttons and adds a red force-close action |
| File Manager KB & Mouse | `com.android.fileexplorer` | Right-click menu, Shift/Ctrl multi-select, and mouse hover/press overlays |
| Glass Context Menu | Target apps | Replaces native `PopupWindow` menus with a Miuix glass overlay |
| Screenshot Frame | `com.miui.screenshot` | Adds tablet device frames and custom back-cover colors to screenshot editing |
| App Tools | Module App (Root) | Batch force-stop configured target apps |

### Environment

| Item | Details |
|---|---|
| Verified Devices | Xiaomi Pad `2410CRP4CC` (`uke`), `25053RP5CC` (`violin`), HyperOS 4.0 / Android 17 (SDK 37) |
| Minimum Android | Android 15 (`minSdk 35`) |
| Framework | LSPosed (libxposed **API 102**, `minApiVersion=102`) |
| Target IME | XiaoAi Input Method `com.xiaomi.type` |
| Personal Assistant | Phone `com.miui.personalassistant` (verified on `25.41.97.00`) |

### Installation

1. Download and install the latest APK from [Releases](https://github.com/Hyacine0336/FancyXiaoAiType/releases).
2. Enable **FancyPad** in LSPosed Manager.
3. Select scopes as needed:
   - Core: `com.xiaomi.type`, `system`, `com.android.systemui`, `com.miui.securitycore`
   - Negative Screen & Widgets: `com.miui.home`, `com.miui.personalassistant`
   - File Manager / Screenshot: `com.android.fileexplorer`, `com.miui.screenshot`
   - Per-app features (HyperViewScale / Stepless Split / Context Menu): enable target apps and force-stop them to re-inject
4. Reboot once after enabling `system` or `com.android.systemui` hooks; other domains only require restarting the target app process.

### Build from Source

| Component | Version |
|---|---|
| JDK | 21+ |
| Gradle / AGP | 9.4.1 / 9.2.1 |
| Kotlin Compose | 2.4.20 |
| Android SDK | `platforms;android-37.2` |
| NDK / CMake | `28.2.13676358` / `4.1.2` |
| Miuix | `0.9.5-beta04` |

```bash
echo "sdk.dir=/path/to/Android/SDK" > local.properties
./gradlew :app:testDebugUnitTest :app:assembleRelease
```

> Pushing any Git tag automatically triggers `.github/workflows/release.yml` to run unit tests, build the APK, and publish a GitHub Release.

---

## License / 许可

For personal learning and device customization only.  
Cursor assets follow their respective upstream licenses: AOSP vectors (Tech-Tac/aosp-cursors, Apache-2.0), material-cursors (varlesh), apple_cursor (ful1e5, GPL-3.0), Google_Cursor / BreezeX_Cursor (ful1e5).

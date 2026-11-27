# Xposed 模块骨架（YukiHookAPI）

基于 YukiHookAPI 1.5.1 的 Xposed 模块起步工程，Kotlin + Gradle Kotlin DSL。

## 依赖

- YukiHookAPI `com.highcapable.yukihookapi:api:1.5.1`
- Xposed API `de.robv.android.xposed:api:82`（compileOnly）
- AGP 8.5.2 / Kotlin 1.9.24 / compileSdk 34 / JDK 17

## 编译

用 Android Studio 打开本目录（会自动同步 Gradle），或命令行：

```bash
./gradlew assembleRelease
# 产物：app/build/outputs/apk/release/app-release-unsigned.apk
```

（首次没有 gradlew 时，用 Android Studio 打开即可，它会自动生成 wrapper）

## 安装

1. 编译出 APK 装到手机
2. LSPosed 管理器 → 模块 → 勾选本模块 → 作用域选目标应用
3. 重启目标应用（或软重启）生效

## 改什么

| 文件 | 作用 |
|---|---|
| MainHook.kt | hook 逻辑入口（onHook 里写） |
| assets/xposed_init | 声明入口类，改包名要同步改 |
| AndroidManifest.xml | xposedmodule 声明 + 作用域 |
| res/values/arrays.xml | 默认 hook 作用域包名 |

## 调试（配合本机 root 桥）

```sh
logcat -d | grep -i yukihook   # 看 hook 日志
ps -A | grep <目标包名>          # 确认进程
```

## 参考

- YukiHookAPI 文档：https://highcapable.github.io/YukiHookAPI/
- 官方模板：https://github.com/HighCapable/YukiHook

## 方案 A：GitHub Actions 云端编译（手机闭环）

已配好 `.github/workflows/build.yml`，推到 GitHub 自动出 debug APK（自动签名，可直接装）。

### 手机端操作步骤

1. 在 GitHub 建一个空仓库
2. 把本目录内容推上去（在 DSH Go 的 Ubuntu 里用 git）：

```bash
cd xposed-module-template
git init
git add .
git commit -m "init xposed module"
git branch -M main
git remote add origin https://github.com/<你的用户名>/<仓库名>.git
git push -u origin main
```

3. 推送后 GitHub 自动开始编译（Actions 页可看进度）
4. 编译完成，到 Actions 页最下方 **Artifacts** 下载 `xposed-module-debug`
5. 装到手机 → LSPosed 勾选 → 重启目标应用

### 之后改代码

改完 `git add . && git commit && git push`，云端自动重新编译，下载新 APK 即可。

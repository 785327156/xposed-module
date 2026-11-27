# 已知良好配置（编译验证通过）

本项目的依赖与工具链是踩坑后验证可用的组合，改之前先看这里，避免重蹈覆辙。

## 工具链
- AGP 8.5.2 / Kotlin 1.9.24 / compileSdk 34 / JDK 17
- Gradle 8.9（云端由 gradle/actions/setup-gradle 提供，无需 wrapper）

## 关键依赖
- YukiHookAPI: `com.highcapable.yukihookapi:api:1.2.1`
  - 1.3.x 依赖 betterandroid 组件，硬性要求 compileSdk 37，本项目 compileSdk 34 会失败
  - 1.5.x 拆分为 yukihook-core/compiler/runtime 多模块，需 KSP，集成方式不同
- Xposed API: `de.robv.android.xposed:api:82`（compileOnly）

## 必需仓库（settings.gradle.kts）
- google()
- mavenCentral()
- maven("https://jitpack.io")        # FreeReflection 等传递依赖在这里
- maven("https://api.xposed.info/")  # de.robv.android.xposed 不在 Maven Central

## 编译
GitHub Actions `.github/workflows/build.yml` → `gradle assembleDebug`
产出 debug APK（自动签名，可直接装），在 Actions 页 Artifacts 下载。

## 本地推送
gh OAuth 登录 + `gh auth setup-git` 已配好，`git push` 免 token。

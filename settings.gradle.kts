pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        // JitPack：YukiHookAPI 传递依赖 FreeReflection 等发布在这里
        maven("https://jitpack.io")
        // Xposed Framework API（de.robv.android.xposed 不在 Maven Central）
        maven("https://api.xposed.info/") {
            content {
                includeGroup("de.robv.android.xposed")
            }
        }
    }
}
rootProject.name = "XposedModuleTemplate"
include(":app")

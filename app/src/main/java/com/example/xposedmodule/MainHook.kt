package com.example.xposedmodule

import com.highcapable.yukihookapi.hook.factory.encase
import com.highcapable.yukihookapi.hook.xposed.proxy.IYukiHookXposedInit

/**
 * Xposed 模块入口，类名需与 assets/xposed_init 一致。
 * 详细 API 见 YukiHookAPI 官方文档：
 * https://highcapable.github.io/YukiHookAPI/
 */
class MainHook : IYukiHookXposedInit {

    override fun onHook() = encase {
        // ===== 1. Hook 系统框架（Zygote 进程，对所有应用生效）=====
        loadZygote {
            // 示例：hook Activity 生命周期
            // ActivityClass.hook {
            //     injectMember {
            //         method { name = "onCreate" }
            //         afterHook {
            //             // 每个 Activity 创建后触发
            //         }
            //     }
            // }
        }

        // ===== 2. Hook 指定应用 =====
        loadApp(name = "com.android.systemui") {
            // 示例：hook 某个类的方法
            // "com.android.systemui.statusbar.phone.PhoneStatusBar"
            //     .toClass()
            //     .method { name = "makeStatusBarView" }
            //     .hook {
            //         before { /* 方法执行前，可改参数 */ }
            //         after { /* 方法执行后，可改返回值 */ }
            //     }
        }
    }

    override fun onInit() {
        // 模块自身进程初始化（可选）
        // 例如：configs { isDebug = true }
    }
}

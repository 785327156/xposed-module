package com.example.xposedmodule

import android.app.Activity
import android.os.Bundle

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 简单入口。进阶可用 YukiHookAPI 的 ModulePreferenceFragment 做配置界面
    }
}

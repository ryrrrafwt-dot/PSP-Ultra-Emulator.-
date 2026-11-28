package com.pspultra.emulator

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 28, 28, 28)
            setBackgroundColor(0xFF101827.toInt())
        }

        val title = TextView(this).apply {
            text = "PSP ULTRA"
            textSize = 30f
            setTextColor(0xFFFFFFFF.toInt())
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "واجهة المشروع جاهزة"
            textSize = 18f
            setTextColor(0xFFB8C7DD.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 18, 0, 12)
        }

        val info = TextView(this).apply {
            text = "هذه نسخة تأسيسية فقط. تشغيل ألعاب PSP يحتاج دمج نواة محاكاة متوافقة وإضافة ملفات ألعاب تملكها قانونياً."
            textSize = 15f
            setTextColor(0xFFE2E8F0.toInt())
            gravity = Gravity.CENTER
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(info)
        setContentView(layout)
    }
}

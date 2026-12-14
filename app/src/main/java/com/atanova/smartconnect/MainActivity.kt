package com.atanova.smartconnect

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 36, 28, 28)
            setBackgroundColor(Color.rgb(246, 248, 251))
        }

        fun text(value: String, size: Float, color: Int = Color.rgb(25, 45, 65), bold: Boolean = false): TextView {
            return TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
                if (bold) setTypeface(null, android.graphics.Typeface.BOLD)
                setPadding(0, 8, 0, 8)
            }
        }

        page.addView(text("ATA SmartConnect", 27f, Color.rgb(23, 60, 89), true))
        page.addView(text("مدیر هوشمند اتصال اینترنت", 16f, Color.DKGRAY))
        page.addView(text("نسخه پایه فنی • 0.1.0", 12f, Color.GRAY))

        status = text("وضعیت: آماده‌سازی پروژه", 18f, Color.rgb(30, 110, 75), true)
        status.setPadding(0, 28, 0, 16)
        page.addView(status)

        page.addView(text("مشخصات تثبیت‌شده", 19f, Color.BLACK, true))
        page.addView(text("• محدوده: تمام ترافیک گوشی (هدف نسخه نهایی)\n• فعالیت: خودکار با امکان انتخاب دستی مسیر\n• شکست همه مسیرها: بازگشت به اینترنت مستقیم\n• حریم خصوصی: عدم ثبت سابقه سایت‌ها\n• هدف: Android 11 و گوشی‌های Xiaomi", 15f))

        page.addView(text("موتورهای برنامه‌ریزی‌شده", 19f, Color.BLACK, true))
        page.addView(text("1. اتصال مستقیم\n2. موتور پراکسی مبتنی بر sing-box\n3. مسیر Tor و پل‌های در دسترس\n4. تشخیص خطا و انتخاب مسیر\n5. پایش و بازیابی خودکار", 15f))

        page.addView(text("مرحله فعلی", 19f, Color.BLACK, true))
        page.addView(text(
            "این APK یک پوسته اولیه قابل‌ساخت است؛ هنوز تونل VPN و موتورهای انتقال ترافیک در آن ادغام نشده‌اند. بنابراین در این نسخه هیچ تغییری در مسیر اینترنت گوشی ایجاد نمی‌شود و برنامه ادعای اتصال فعال نمی‌کند.",
            14f, Color.rgb(125, 75, 20)
        ))

        val testButton = Button(this).apply {
            text = "بررسی وضعیت شبکه (آزمایشی)"
            setOnClickListener {
                status.text = "وضعیت: پوسته برنامه اجرا شد؛ موتور شبکه هنوز اضافه نشده است"
            }
        }
        page.addView(testButton)

        val note = text(
            "حریم خصوصی: در نسخه پایه هیچ آدرس سایتی ذخیره یا ارسال نمی‌شود. در نسخه‌های بعدی نیز فقط آمار فنی حداقلی و بدون تاریخچه دامنه‌ها طراحی خواهد شد.",
            12f, Color.GRAY
        )
        note.setPadding(0, 22, 0, 0)
        page.addView(note)

        val scroll = ScrollView(this)
        scroll.addView(page)
        setContentView(scroll)
    }
}

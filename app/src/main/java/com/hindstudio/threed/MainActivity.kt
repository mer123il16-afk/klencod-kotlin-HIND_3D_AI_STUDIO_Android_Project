package com.hindstudio.threed

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val pickImage = 1001
    private val pickModel = 1002
    private var selectedImage: Uri? = null
    private lateinit var imageStatus: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(12, 13, 25)
        window.navigationBarColor = android.graphics.Color.rgb(12, 13, 25)
        buildScreen()
    }

    private fun buildScreen() {
        val bg = 0xFF0C0D19.toInt()
        val panel = 0xFF191B2D.toInt()
        val purple = 0xFF8B6CFF.toInt()
        val white = 0xFFF4F2FF.toInt()

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 28, 22, 22)
            setBackgroundColor(bg)
            layoutDirection = View.LAYOUT_DIRECTION_RTL
        }

        val brand = TextView(this).apply {
            text = "HIND 3D"
            textSize = 15f
            setTextColor(0xFFB8A8FF.toInt())
            gravity = Gravity.CENTER
        }
        page.addView(brand, matchWrap())

        val title = TextView(this).apply {
            text = "استوديو تحويل الصور إلى 3D"
            textSize = 25f
            setTextColor(white)
            gravity = Gravity.CENTER
            setPadding(0, 18, 0, 8)
        }
        page.addView(title, matchWrap())

        val subtitle = TextView(this).apply {
            text = "جهّز أصولك ثلاثية الأبعاد لمشاريع الألعاب"
            textSize = 14f
            setTextColor(0xFFAAAABD.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 24)
        }
        page.addView(subtitle, matchWrap())

        imageStatus = TextView(this).apply {
            text = "لم تختر صورة بعد"
            textSize = 15f
            setTextColor(white)
            gravity = Gravity.CENTER
            setPadding(12, 30, 12, 30)
            setBackgroundColor(panel)
        }
        page.addView(imageStatus, LinearLayout.LayoutParams(-1, 150).apply { bottomMargin = 14 })

        page.addView(actionButton("اختيار صورة من الهاتف", purple) { openPicker("image/*", pickImage) }, matchWrap())
        page.addView(actionButton("استيراد مجسم ثلاثي الأبعاد", 0xFF34364D.toInt()) {
            openPicker("*/*", pickModel)
        }.apply { }, LinearLayout.LayoutParams(-1, -2).apply { topMargin = 10 })

        val formats = TextView(this).apply {
            text = "صيغ الألعاب المستهدفة\nGLB  •  GLTF  •  OBJ  •  FBX  •  STL  •  PLY"
            textSize = 14f
            setTextColor(0xFFD8D5E8.toInt())
            gravity = Gravity.CENTER
            setPadding(12, 22, 12, 22)
        }
        page.addView(formats, matchWrap())

        val note = TextView(this).apply {
            text = "مهم: اختيار الصورة واستيراد الملفات يعملان حالياً. إنشاء مجسم حقيقي من صورة واحدة يحتاج محرك ذكاء اصطناعي متخصصاً واتصالاً بالخدمة؛ لم أضع زر تحويل وهمياً. سيتم ربط محرك التوليد في المرحلة التالية."
            textSize = 12f
            setTextColor(0xFFFFD58A.toInt())
            gravity = Gravity.CENTER
            setPadding(14, 16, 14, 16)
            setBackgroundColor(0xFF292235.toInt())
        }
        page.addView(note, matchWrap())

        setContentView(page)
    }

    private fun openPicker(type: String, request: Int) {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            this.type = type
        }
        startActivityForResult(intent, request)
    }

    @Deprecated("Deprecated in Android API; kept for broad device compatibility")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode != RESULT_OK) return
        val uri = data?.data ?: return
        when (requestCode) {
            pickImage -> {
                selectedImage = uri
                imageStatus.text = "تم اختيار الصورة بنجاح\n$uri"
                Toast.makeText(this, "تم اختيار الصورة", Toast.LENGTH_SHORT).show()
            }
            pickModel -> {
                imageStatus.text = "تم اختيار ملف مجسم\n$uri\nيمكن فتحه أو نسخه من مدير الملفات."
                Toast.makeText(this, "تم استيراد مرجع الملف", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun actionButton(label: String, color: Int, action: () -> Unit) =
        Button(this).apply {
            text = label
            textSize = 15f
            setTextColor(0xFFFFFFFF.toInt())
            setBackgroundColor(color)
            setOnClickListener { action() }
        }

    private fun matchWrap() = LinearLayout.LayoutParams(-1, -2)
}
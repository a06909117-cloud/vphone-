package com.example.vphone3

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(15, 19, 32)
    private val card = Color.rgb(31, 39, 58)
    private val blue = Color.rgb(65, 130, 255)
    private val white = Color.WHITE

    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        showHome()
    }

    private fun savedServer(): String? =
        getSharedPreferences("vphone", MODE_PRIVATE).getString("server", null)

    private fun showHome() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 25, 22, 25)
            setBackgroundColor(bg)
        }
        val scroll = ScrollView(this)
        scroll.addView(root)
        setContentView(scroll)

        text(root, "VPHONE", 30f, true, white)
        text(root, "CLOUD ANDROID", 13f, true, blue)
        text(root, "Your virtual Android device", 14f, false)

        val device = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 25, 20, 25)
            background = rounded(card, 22)
        }
        text(device, "MY VIRTUAL PHONE", 17f, true)
        text(device, "Android Cloud Device", 14f, false)

        status = TextView(this).apply {
            text = if (savedServer() == null) "Status: Server belum diatur"
                   else "Status: Server tersimpan"
            textSize = 14f
            setTextColor(Color.YELLOW)
            setPadding(0, 18, 0, 10)
        }
        device.addView(status)
        root.addView(device, params())

        text(root, "\nKONTROL PERANGKAT", 18f, true)
        button(root, "▶  Buka Virtual Phone") { showVirtualScreen() }
        button(root, "■  Stop Virtual Phone") {
            message("Belum aktif", "Butuh API kontrol di server.")
        }
        button(root, "↻  Restart Virtual Phone") {
            message("Belum aktif", "Butuh API kontrol di server.")
        }

        text(root, "\nKONEKSI CLOUD", 18f, true)
        button(root, "☁  Atur Server Cloud") { showServerSettings() }
        button(root, "▣  Buka Virtual Screen") { showVirtualScreen() }

        text(root, "\nVPhone Cloud Controller v1.1", 12f, false, Color.LTGRAY)
    }

    private fun showServerSettings() {
        val input = EditText(this)
        input.hint = "http://IP_SERVER:8000"
        input.setText(savedServer() ?: "")

        val box = LinearLayout(this)
        box.orientation = LinearLayout.VERTICAL
        box.setPadding(40, 10, 40, 0)
        box.addView(input)

        android.app.AlertDialog.Builder(this)
            .setTitle("Cloud Connection")
            .setMessage("Masukkan alamat server cloud Android.")
            .setView(box)
            .setNegativeButton("Batal", null)
            .setPositiveButton("Simpan") { _, _ ->
                val address = input.text.toString().trim()
                if (address.startsWith("http://") || address.startsWith("https://")) {
                    val prefs = getSharedPreferences("vphone", MODE_PRIVATE)
                    prefs.edit().putString("server", address).apply()
                    status.text = "Status: Server tersimpan"
                    message("Tersimpan", "Tekan Buka Virtual Screen untuk terhubung.")
                } else {
                    message("Alamat belum valid", "Awali dengan http:// atau https://")
                }
            }
            .show()
    }

    private fun showVirtualScreen() {
        val url = savedServer()
        if (url == null) {
            message("Server kosong", "Atur server cloud dulu.")
            return
        }

        val web = WebView(this)
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.webViewClient = WebViewClient()
        web.loadUrl(url)

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setBackgroundColor(bg)
        root.addView(web, LinearLayout.LayoutParams(-1, 0, 1f))
        button(root, "Kembali ke Home") { showHome() }
        setContentView(root)
    }

    private fun button(parent: LinearLayout, title: String, action: () -> Unit) {
        val b = Button(this)
        b.text = title
        b.textSize = 14f
        b.setTextColor(white)
        b.backgroundTintList = android.content.res.ColorStateList.valueOf(blue)
        b.setOnClickListener { action() }
        parent.addView(b, params())
    }

    private fun text(
        parent: LinearLayout,
        value: String,
        size: Float,
        bold: Boolean = false,
        color: Int = white
    ) {
        val t = TextView(this)
        t.text = value
        t.textSize = size
        t.setTextColor(color)
        if (bold) t.setTypeface(null, Typeface.BOLD)
        parent.addView(t)
    }

    private fun params(): LinearLayout.LayoutParams {
        val p = LinearLayout.LayoutParams(-1, -2)
        p.topMargin = 10
        return p
    }

    private fun rounded(color: Int, radius: Int): GradientDrawable {
        val g = GradientDrawable()
        g.setColor(color)
        g.cornerRadius = radius.toFloat()
        return g
    }

    private fun message(title: String, body: String) {
        android.app.AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(body)
            .setPositiveButton("OK", null)
            .show()
    }
}

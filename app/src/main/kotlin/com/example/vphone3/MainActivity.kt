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
        getSharedPreferences("vphone", MODE_PRIVATE).

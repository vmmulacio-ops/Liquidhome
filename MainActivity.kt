package com.manu.liquidhome

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.KeyEvent
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private val apps = mutableListOf<android.content.pm.ResolveInfo>()
    private lateinit var dock: LinearLayout
    private lateinit var clock: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.systemUiVisibility =
            (View.SYSTEM_UI_FLAG_FULLSCREEN or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
             View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or View.SYSTEM_UI_FLAG_LAYOUT_STABLE)
        buildScreen()
        loadApps()
        updateClock()
    }

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    private fun rounded(color: Int, stroke: Int = 0): GradientDrawable =
        GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = dp(24).toFloat()
            setColor(color)
            if (stroke != 0) setStroke(dp(2), stroke)
        }

    private fun text(value: String, size: Float, color: Int = Color.WHITE, bold: Boolean = false): TextView =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(Typeface.DEFAULT, Typeface.BOLD)
            gravity = Gravity.CENTER_VERTICAL
        }

    private fun buildScreen() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(34), dp(24), dp(34), dp(26))
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(4, 10, 34), Color.rgb(15, 24, 83), Color.rgb(38, 13, 74), Color.rgb(5, 8, 28))
            )
        }
        setContentView(root)

        val top = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        top.addView(text("LIQUID HOME", 16f, 0xFFBFD8FF.toInt(), true),
            LinearLayout.LayoutParams(0, dp(46), 1f))
        clock = text("", 30f, Color.WHITE, true)
        top.addView(clock)
        root.addView(top)

        val middle = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(0, dp(24), 0, dp(24))
        }
        val side = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = rounded(0x553D5B9C, 0x668FBFFF)
            setPadding(dp(18), dp(14), dp(18), dp(14))
        }
        listOf("⌂   Inicio", "▦   Aplicaciones", "◈   Favoritos", "⚙   Ajustes").forEachIndexed { index, label ->
            val item = text(label, 17f, if (index == 0) 0xFFFFFFFF.toInt() else 0xFFD9E5FF.toInt(), index == 0)
            item.setPadding(dp(8), dp(9), dp(8), dp(9))
            side.addView(item)
        }
        middle.addView(side, LinearLayout.LayoutParams(dp(220), dp(250)))
        val welcome = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(40), 0, 0, 0)
        }
        welcome.addView(text("Tu espacio. Tu pantalla.", 32f, Color.WHITE, true))
        welcome.addView(text("Sin recomendaciones. Solo tus aplicaciones.", 17f, 0xFFD0DFFF.toInt()))
        middle.addView(welcome, LinearLayout.LayoutParams(0, dp(250), 1f))
        root.addView(middle, LinearLayout.LayoutParams(-1, 0, 1f))

        val label = text("TUS APLICACIONES", 13f, 0xFFBFD8FF.toInt(), true)
        label.setPadding(dp(8), 0, 0, dp(10))
        root.addView(label)

        dock = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            background = rounded(0x664C5D9C, 0x668FBFFF)
            setPadding(dp(12), dp(12), dp(12), dp(12))
        }
        root.addView(dock, LinearLayout.LayoutParams(-1, dp(132)))
        val hint = text("Usa ◀ ▶ para moverte · OK para abrir · Atrás para volver", 12f, 0xFFB8C9ED.toInt())
        hint.gravity = Gravity.CENTER
        val hintParams = LinearLayout.LayoutParams(-1, dp(28))
        hintParams.topMargin = dp(8)
        root.addView(hint, hintParams)
    }

    @Suppress("DEPRECATION")
    private fun loadApps() {
        val intent = Intent(Intent.ACTION_MAIN, null).addCategory(Intent.CATEGORY_LAUNCHER)
        val pm = packageManager
        val found = pm.queryIntentActivities(intent, 0)
            .filter { it.activityInfo.packageName != packageName }
            .sortedBy { it.loadLabel(pm).toString().lowercase() }
        apps.clear()
        apps.addAll(found)
        dock.removeAllViews()
        val shown = found.take(8)
        for ((index, info) in shown.withIndex()) {
            val appName = info.loadLabel(pm).toString()
            val tile = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                background = rounded(if (index == 0) 0x884C82D8.toInt() else 0x334C70B8, if (index == 0) 0xFF9DD2FF.toInt() else 0)
                isFocusable = true
                isFocusableInTouchMode = true
                setPadding(dp(8), dp(8), dp(8), dp(8))
                setOnClickListener { launch(info.activityInfo.packageName) }
                setOnKeyListener { _, keyCode, event ->
                    if (event.action == KeyEvent.ACTION_UP && (keyCode == KeyEvent.KEYCODE_DPAD_CENTER || keyCode == KeyEvent.KEYCODE_ENTER)) {
                        launch(info.activityInfo.packageName); true
                    } else false
                }
            }
            val icon = ImageView(this).apply {
                setImageDrawable(info.loadIcon(pm))
                scaleType = ImageView.ScaleType.FIT_CENTER
            }
            tile.addView(icon, LinearLayout.LayoutParams(dp(48), dp(48)))
            val name = text(appName, 11f, Color.WHITE, true)
            name.gravity = Gravity.CENTER
            name.maxLines = 1
            tile.addView(name, LinearLayout.LayoutParams(dp(100), dp(22)))
            val params = LinearLayout.LayoutParams(0, dp(100), 1f)
            params.marginStart = dp(5); params.marginEnd = dp(5)
            dock.addView(tile, params)
        }
        if (shown.isEmpty()) {
            dock.addView(text("No se encontraron aplicaciones instaladas.", 16f))
        } else {
            dock.getChildAt(0).requestFocus()
        }
    }

    private fun launch(pkg: String) {
        val launch = packageManager.getLaunchIntentForPackage(pkg) ?: return
        try { startActivity(launch) } catch (_: Exception) { }
    }

    private fun updateClock() {
        val fmt = java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault())
        clock.text = fmt.format(java.util.Date())
        clock.postDelayed({ updateClock() }, 30_000)
    }

    override fun onResume() {
        super.onResume()
        if (::dock.isInitialized) loadApps()
    }
}

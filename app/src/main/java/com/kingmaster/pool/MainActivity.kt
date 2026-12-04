package com.kingmaster.pool

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private val bg = Color.rgb(10, 10, 10)
    private val panel = Color.rgb(25, 25, 25)
    private val gold = Color.rgb(225, 180, 65)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        showHome()
    }

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    private fun base(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
            setPadding(dp(20), dp(18), dp(20), dp(20))
        }
    }

    private fun title(text: String, size: Float, color: Int = white): TextView =
        TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(color)
            gravity = Gravity.CENTER
            setPadding(0, dp(8), 0, dp(8))
        }

    private fun button(text: String, action: () -> Unit): Button =
        Button(this).apply {
            this.text = text
            setTextColor(Color.BLACK)
            setBackgroundColor(gold)
            textSize = 15f
            isAllCaps = false
            setOnClickListener { action() }
        }

    private fun card(root: LinearLayout, view: View) {
        val wrap = LinearLayout(this).apply {
            setBackgroundColor(panel)
            setPadding(dp(12), dp(10), dp(12), dp(10))
            addView(view, LinearLayout.LayoutParams(-1, -2))
        }
        val lp = LinearLayout.LayoutParams(-1, -2)
        lp.bottomMargin = dp(12)
        root.addView(wrap, lp)
    }

    private fun showHome() {
        val root = base()
        root.addView(title("🎱 KINGMASTER", 28f, gold))
        root.addView(title("8 BALL POOL • PRACTICE PANEL", 13f, white))
        root.addView(title("BLACK  ✦  GOLD EDITION", 12f, gold))
        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        card(content, button("🎯  Shot Angle Calculator") { showAngle() })
        card(content, button("⚡  Power Guide") { showInfo("POWER GUIDE", "Practice with gentle, medium and firm shots. Start with low power for accurate positioning, then adjust based on distance.") })
        card(content, button("🔄  Bank Shot Practice") { showInfo("BANK SHOT PRACTICE", "Use the table cushions as reflection guides. Practise one-cushion shots slowly and observe how the rebound changes with the entry angle.") })
        card(content, button("🎱  Spin Guide") { showInfo("SPIN GUIDE", "Centre hit: straighter cue-ball travel. Top spin: cue ball continues forward. Back spin: cue ball checks backward. Side spin: practise carefully because it changes the rebound angle.") })
        card(content, button("📚  Practice Tips") { showInfo("PRACTICE TIPS", "Plan the next ball before shooting, keep the cue ball under control, and choose the easiest available pocket rather than the hardest shot.") })
        root.addView(title("Independent practice helper • No game modification", 11f, Color.LTGRAY))
        setContentView(root)
    }

    private fun showAngle() {
        val root = base()
        root.addView(title("SHOT ANGLE CALCULATOR", 22f, gold))
        root.addView(title("Enter approximate table coordinates (0–100)", 13f))
        val x1 = field("Cue ball X")
        val y1 = field("Cue ball Y")
        val x2 = field("Target ball X")
        val y2 = field("Target ball Y")
        listOf(x1, y1, x2, y2).forEach { root.addView(it) }
        val result = title("Angle: —", 20f, gold)
        root.addView(result)
        root.addView(button("CALCULATE") {
            try {
                val dx = x2.text.toString().toDouble() - x1.text.toString().toDouble()
                val dy = y2.text.toString().toDouble() - y1.text.toString().toDouble()
                val angle = Math.toDegrees(kotlin.math.atan2(dy, dx))
                result.text = "Direction: %.1f°".format(angle)
            } catch (_: Exception) {
                result.text = "Please enter all four values."
            }
        })
        root.addView(button("← BACK") { showHome() })
        setContentView(root)
    }

    private fun field(hintText: String): EditText = EditText(this).apply {
        hint = hintText
        setHintTextColor(Color.GRAY)
        setTextColor(white)
        textSize = 16f
        inputType = 8194
        setPadding(dp(12), dp(8), dp(12), dp(8))
    }

    private fun showInfo(heading: String, body: String) {
        val root = base()
        root.addView(title(heading, 22f, gold))
        root.addView(title(body, 17f, white))
        root.addView(button("← BACK") { showHome() })
        setContentView(root)
    }
}

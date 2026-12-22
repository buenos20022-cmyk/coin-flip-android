package com.example.coinflip

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.animation.DecelerateInterpolator
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var coin: ImageView
    private lateinit var result: TextView
    private lateinit var tossButton: Button
    private var isTossing = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(12, 20, 39)
        window.navigationBarColor = Color.rgb(12, 20, 39)
        window.decorView.systemUiVisibility = 0

        val navy = Color.rgb(12, 20, 39)
        val gold = Color.rgb(241, 190, 74)
        val screen = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(28), dp(36), dp(28), dp(32))
            setBackgroundColor(navy)
        }
        setContentView(screen)

        val title = TextView(this).apply {
            text = "Орёл или решка"
            textSize = 28f
            typeface = Typeface.create("sans-serif-medium", Typeface.BOLD)
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        screen.addView(title, matchWrap())

        val subtitle = TextView(this).apply {
            text = "Сделайте выбор — монета решит"
            textSize = 16f
            setTextColor(Color.rgb(184, 194, 212))
            gravity = Gravity.CENTER
        }
        val subParams = matchWrap().apply { topMargin = dp(12) }
        screen.addView(subtitle, subParams)

        coin = ImageView(this).apply {
            setImageResource(R.drawable.coin_sprite)
            scaleType = ImageView.ScaleType.FIT_CENTER
            contentDescription = "Золотая монета"
            elevation = dp(12).toFloat()
        }
        val coinParams = LinearLayout.LayoutParams(dp(240), dp(240)).apply {
            topMargin = dp(36)
            bottomMargin = dp(24)
            gravity = Gravity.CENTER
        }
        screen.addView(coin, coinParams)

        result = TextView(this).apply {
            text = "Нажмите, чтобы начать"
            textSize = 21f
            typeface = Typeface.create("sans-serif-medium", Typeface.BOLD)
            setTextColor(gold)
            gravity = Gravity.CENTER
        }
        screen.addView(result, matchWrap())

        tossButton = Button(this).apply {
            text = "БРОСИТЬ МОНЕТУ"
            textSize = 16f
            isAllCaps = false
            setTextColor(navy)
            setBackgroundTintList(android.content.res.ColorStateList.valueOf(gold))
            setOnClickListener { flipCoin() }
        }
        val buttonParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, dp(58)).apply {
            topMargin = dp(34)
        }
        screen.addView(tossButton, buttonParams)

        val hint = TextView(this).apply {
            text = "Случайный результат • без ставок"
            textSize = 13f
            setTextColor(Color.rgb(138, 151, 176))
            gravity = Gravity.CENTER
        }
        screen.addView(hint, LinearLayout.LayoutParams(matchWidth(), dp(44)))
    }

    private fun flipCoin() {
        if (isTossing) return
        isTossing = true
        tossButton.isEnabled = false
        result.text = "Монета в воздухе…"
        val side = tossCoin()
        val spin = ObjectAnimator.ofFloat(coin, View.ROTATION_Y, 0f, 1440f)
        val lift = ObjectAnimator.ofFloat(coin, View.TRANSLATION_Y, 0f, -dp(30).toFloat(), 0f)
        AnimatorSet().apply {
            playTogether(spin, lift)
            duration = 1100
            interpolator = DecelerateInterpolator()
            addListener(object : android.animation.AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: android.animation.Animator) {
                    result.text = "Выпал ${side.label}!"
                    isTossing = false
                    tossButton.isEnabled = true
                }
                override fun onAnimationCancel(animation: android.animation.Animator) {
                    isTossing = false
                    tossButton.isEnabled = true
                }
            })
            start()
        }
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
    private fun matchWrap() = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT)
    private fun matchWidth() = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT)
}

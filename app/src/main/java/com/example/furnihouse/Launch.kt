package com.example.furnihouse

import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.content.Intent
import android.os.Bundle
import android.util.TypedValue
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Launch : AppCompatActivity() {

    private val splashDelay = 3000L


    private fun Float.dp(): Float =
        TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, this, resources.displayMetrics)


    private fun wave(v: View, delay: Long) {
        val amp = 8f.dp()
        ObjectAnimator.ofFloat(v, View.TRANSLATION_Y, 0f, -amp, 0f, amp, 0f).apply {
            duration = 900
            startDelay = delay
            repeatCount = ValueAnimator.INFINITE
        }.start()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_launch)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        // start dot animations
        wave(findViewById(R.id.dot1), 0L)
        wave(findViewById(R.id.dot2), 150L)
        wave(findViewById(R.id.dot3), 300L)

        // auto navigate to next page after delay
        window.decorView.postDelayed({
            startActivity(Intent(this, Launch2::class.java))
            finish()
        }, splashDelay)
    }
}

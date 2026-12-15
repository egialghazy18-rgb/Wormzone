package com.worm.zone

import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var gameLayout: LinearLayout
    private lateinit var scoreText: TextView
    private lateinit var startButton: Button
    private lateinit var handler: Handler
    private var score = 0
    private var isGameRunning = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        handler = Handler(Looper.getMainLooper())
        gameLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 16, 16, 16)
            layoutParams = FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
            gravity = Gravity.CENTER
        }
        scoreText = TextView(this).apply {
            text = "Score: 0"
            textSize = 24f
            setPadding(0, 16, 0, 16)
        }
        startButton = Button(this).apply {
            text = "Start Game"
            setOnClickListener { startGame() }
        }
        gameLayout.addView(scoreText)
        gameLayout.addView(startButton)
        setContentView(gameLayout)
    }

    private fun startGame() {
        if (isGameRunning) return
        isGameRunning = true
        startButton.isEnabled = false
        score = 0
        scoreText.text = "Score: 0"
        handler.postDelayed({ updateScore() }, 1000)
    }

    private fun updateScore() {
        if (!isGameRunning) return
        score += 1
        scoreText.text = "Score: $score"
        handler.postDelayed({ updateScore() }, 1000)
    }

    override fun onPause() {
        super.onPause()
        isGameRunning = false
        handler.removeCallbacksAndMessages(null)
    }

    override fun onResume() {
        super.onResume()
        if (isGameRunning) {
            startButton.isEnabled = false
            handler.postDelayed({ updateScore() }, 1000)
        } else {
            startButton.isEnabled = true
        }
    }
}
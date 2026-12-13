package com.neonrush.prank

import android.app.Activity
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private var tone: ToneGenerator? = null
    private val handler = Handler(Looper.getMainLooper())
    private var playing = false

    private val siren = object : Runnable {
        override fun run() {
            if (!playing) return
            tone?.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 1800)
            handler.postDelayed(this, 2100)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(8, 8, 18)
        window.navigationBarColor = Color.rgb(8, 8, 18)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 32, 28, 32)
            setBackgroundColor(Color.rgb(8, 8, 18))
        }
        val title = TextView(this).apply {
            text = "NEON RUSH"
            textSize = 34f
            setTextColor(Color.rgb(0, 230, 255))
            gravity = Gravity.CENTER
        }
        val status = TextView(this).apply {
            text = "⚡ BONUS ROUND ACTIVATED ⚡\n\nЭто звуковой пранк. Телефон в порядке."
            textSize = 18f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 28, 0, 30)
        }
        val stop = Button(this).apply {
            text = "STOP SOUND"
            setOnClickListener {
                stopSiren()
                status.text = "ROUND OVER 😂\nЗвук выключен."
            }
        }
        val replay = Button(this).apply {
            text = "PLAY AGAIN"
            setOnClickListener {
                startSiren()
                status.text = "BONUS ROUND ACTIVATED ⚡\nНажми STOP SOUND, чтобы выключить."
            }
        }
        root.addView(title, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        root.addView(status, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        root.addView(stop, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        root.addView(replay, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        setContentView(root)
        startSiren()
    }

    private fun startSiren() {
        stopSiren()
        tone = ToneGenerator(AudioManager.STREAM_MUSIC, 55)
        playing = true
        handler.post(siren)
    }

    private fun stopSiren() {
        playing = false
        handler.removeCallbacks(siren)
        tone?.release()
        tone = null
    }

    override fun onStop() {
        stopSiren()
        super.onStop()
    }

    override fun onDestroy() {
        stopSiren()
        super.onDestroy()
    }
}

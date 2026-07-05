package com.countDownApp

import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar


class MainActivity : AppCompatActivity() {

    val startingTimeInMilliseconds: Long = 25 * 60 * 1000
    var remainingTime: Long = startingTimeInMilliseconds
    var timer:CountDownTimer? = null
    var isTimerRunning = false
    lateinit var timerTextView: TextView
    lateinit var resetTextView: TextView
    lateinit var startButton: Button
    lateinit var titleTextView: TextView
    lateinit var progressBar: ProgressBar



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        initializeVariables()

        startButton.setOnClickListener {
            if (!isTimerRunning) {
                titleTextView.text = resources.getText(R.string.keep_going)
                startTimer()
            }
        }

        resetTextView.setOnClickListener {
            resetTimer()
            titleTextView.text =resources.getText(R.string.take_pomodoro)

        }
    }

    private fun startTimer() {
        timer = object : CountDownTimer(remainingTime, 1000) {
            override fun onTick(timeLeft: Long) {
                remainingTime = timeLeft
                updateTimerText()
                progressBar.progress = remainingTime.toDouble().div(startingTimeInMilliseconds.toDouble()).times(100).toInt()
            }

            override fun onFinish() {
                Snackbar.make(timerTextView, "Timer is finished", Snackbar.LENGTH_SHORT).show()
                isTimerRunning=false
            }
        }.start()
        isTimerRunning=true
    }

    private fun resetTimer() {
        timer?.cancel()
        remainingTime = startingTimeInMilliseconds
        updateTimerText()
        isTimerRunning=false
        progressBar.progress=100
    }

    fun initializeVariables() {
        timerTextView = findViewById(R.id.timer)
        resetTextView = findViewById(R.id.reset)
        startButton = findViewById(R.id.startButton)
        titleTextView = findViewById(R.id.tittleTextView)
        progressBar=findViewById(R.id.progressBar)
    }

    fun updateTimerText() {
        val minutes = (remainingTime / 1000).div(60)
        val seconds = (remainingTime / 1000).mod(60)
        val formatedTime =String.format("%02d : %02d", minutes, seconds)
        timerTextView.text = formatedTime
    }
}

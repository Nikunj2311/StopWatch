package com.example.stopwatch

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var timerTextView: TextView
    private lateinit var startButton: ImageButton
    private lateinit var pauseButton: ImageButton
    private lateinit var restartButton: ImageButton
// lateinit var are used for defineing the variable later

    private var isRunning=false
    private var elapsedTime = 0L // Time in millisecond.
    private var handler= Handler(Looper.getMainLooper())  // handler looper are used to post and schedule task
    private lateinit var runnable: Runnable

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //initialize buttons

        timerTextView=findViewById<TextView>(R.id.textView)
        startButton=findViewById<ImageButton>(R.id.play)
        pauseButton=findViewById<ImageButton>(R.id.pause)
        restartButton=findViewById<ImageButton>(R.id.reset)

        //runnable for updating the timer
        runnable= object : Runnable {
            override fun run() {
                if(isRunning) {
                    elapsedTime += 1000  // means 1 seconds
                    timerTextView.text = formatTime(elapsedTime)
                    handler.postDelayed(this,1000)  //repeat every second
                }
            }
        }

        // start button
        startButton.setOnClickListener{
            if(!isRunning){
                isRunning=true
                handler.post(runnable)  //start the timer
            }
        }

        // pause button
        pauseButton.setOnClickListener{
            isRunning=false
            handler.removeCallbacks(runnable)  // stop updating the timer
        }

        // reset button
        restartButton.setOnClickListener{
            isRunning=false
            handler.removeCallbacks(runnable)  // stop the timer
            elapsedTime=0L
            timerTextView.text="00:00:00" // reset the value
        }
    }

    private fun formatTime(millisecond: Long):String{
        val seconds=(millisecond/1000)%60  // mod 60 is used as we know that the seconds,minute can not acced then 60
        val minutes=(millisecond/(1000*60))%60
        val hours= (millisecond/(1000*60*60))
        return String.format("%02d:%02d:%02d",hours,minutes,seconds)  // 0 indicate the number should be 0-padded
                                                                        //2 indicate the minimum with
    }
}
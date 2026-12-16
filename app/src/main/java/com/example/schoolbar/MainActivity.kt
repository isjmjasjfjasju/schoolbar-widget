package com.example.schoolbar
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tv = TextView(this)
        tv.text = Schedule.getDayName(Schedule.getDayIndex()) + "\n" + Schedule.currentInfo()
        tv.textSize = 20f
        setContentView(tv)
    }
}

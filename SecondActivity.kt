package com.example.userinfosender

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)
        val nameFromIntent = intent.getStringExtra("name_key") ?: "N/A"
        val ageFromBundle = intent.extras?.getInt("age_key", -1) ?: -1
        val userFromParcelable = intent.getParcelableExtra<User>("user_key")

        val singletonName = UserHolder.name
        val singletonAge = UserHolder.age
        val singletonAddress = UserHolder.address

        val displayText = """
            From Intent Extra:
            Name = $nameFromIntent
            
            From Bundle:
            Age = $ageFromBundle
            
            From Parcelable:
            Name = ${userFromParcelable?.name}
            Age = ${userFromParcelable?.age}
            Address = ${userFromParcelable?.address}
            
            From Singleton:
            Name = $singletonName
            Age = $singletonAge
            Address = $singletonAddress
        """.trimIndent()

        findViewById<TextView>(R.id.textViewResult).text = displayText
    }
}
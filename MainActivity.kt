package com.example.userinfosender

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var nameEditText: EditText
    private lateinit var ageEditText: EditText
    private lateinit var addressEditText: EditText
    private lateinit var sendButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        nameEditText = findViewById(R.id.editName)
        ageEditText = findViewById(R.id.editAge)
        addressEditText = findViewById(R.id.editAddress)
        sendButton = findViewById(R.id.buttonSend)

        sendButton.setOnClickListener()
        {
            val name = nameEditText.text.toString()
            val age = ageEditText.text.toString().toIntOrNull() ?: 0
            val address = addressEditText.text.toString()

            // Using Intent Extras
            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("name_key", name)

            // Using Bundle
            val bundle = Bundle()
            bundle.putInt("age_key", age)
            intent.putExtras(bundle)

            //Using Parcelable
            val user = User(name, age, address)
            intent.putExtra("user_key", user)

            //Using Singleton
            UserHolder.name = name
            UserHolder.age = age
            UserHolder.address = address

            startActivity(intent)
        }

    }
}


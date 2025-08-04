package com.sabiha.bsse51f23s018.smartstudentdashboardapp

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {
    private lateinit var sharedPreferences: SharedPreferences
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val pref=getSharedPreferences("Mypref",MODE_PRIVATE)
        val isloggedin=pref.getBoolean("isloggedin",false)
        if(isloggedin)
        {
            startActivity(Intent(this@LoginActivity, MainActivity::class.java))
            finish()
        }
        val name=findViewById<EditText>(R.id.name)
        val email=findViewById<EditText>(R.id.email)
        val password=findViewById<EditText>(R.id.password)
        val btn=findViewById<Button>(R.id.login)
        btn.setOnClickListener {
            val Email=email.text.toString()
            val Password=password.text.toString()
            val Name=name.text.toString()
            if(Email.isEmpty()||Password.isEmpty())
            {
                Toast.makeText(this,"Please fill both field", Toast.LENGTH_SHORT).show()

            }

          else
            {
                val editor=pref.edit()
                editor.putBoolean("isloggedin",true)
                editor.putString("username",Name)
                editor.apply()
                startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                finish()
                Toast.makeText(this,"login successfull", Toast.LENGTH_SHORT).show()
            }

        }

    }
}
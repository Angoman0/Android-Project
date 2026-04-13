package com.isaac.farasi_sokogarden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        //https://isaacndirangu.alwaysdata.net/api/mpesa_payment
        //https://isaacndirangu.alwaysdata.net/api/getproductdetails
        //https://isaacndirangu.alwaysdata.net/api/addproducts
        //https://isaacndirangu.alwaysdata.net/api/signin
        //https://isaacndirangu.alwaysdata.net/api/signup

        val signUp=findViewById<Button>(R.id.signup)
        signUp.setOnClickListener {

            val signUpIntent= Intent(applicationContext, SignUp::class.java)
            startActivity(signUpIntent)

        }

        val signIn=findViewById<Button>(R.id.signin)
        signIn.setOnClickListener {

            val signInIntent= Intent(applicationContext,SignIn::class.java)
            startActivity(signInIntent)


        }







    }
}
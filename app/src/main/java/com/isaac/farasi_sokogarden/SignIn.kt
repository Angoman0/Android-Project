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
import com.bumptech.glide.request.Request
import com.loopj.android.http.RequestParams

class SignIn : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }
        val link = findViewById<TextView>(R.id.signin_link)
        link.setOnClickListener {

            val linkIntent = Intent(applicationContext, SignUp::class.java)
            startActivity(linkIntent)

        }

        //find the edittext buttons by id


        val email = findViewById<EditText>(R.id.email)
        val password=findViewById<EditText>(R.id.password)
        val btn=findViewById<Button>(R.id.btn)

        btn.setOnClickListener {
            val api="https://isaacndirangu.alwaysdata.net/api/signin"

            //request param is the container used to collect the user details(form data)..inatuma value kwa data base in form of key and vallue

            val data= RequestParams()

            data.put("email",email.text.toString())
            data.put("password",password.text.toString().trim()) //.trim ni ya kutoa spaces after or before the password


            //APi helper-it delivers our data to the api
            val helper= ApiHelper(applicationContext)//calling inside this activity
            helper.post_login(api,data)

        }


    }
}
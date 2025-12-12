package com.example.tenizencode

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.app.ActivityOptionsCompat
import androidx.core.util.Pair
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        postponeEnterTransition()
        startPostponedEnterTransition()
        var icon = findViewById<ImageView>(R.id.ImageRegis)
        var title = findViewById<TextView>(R.id.TextTitleRegis)
        var username = findViewById<EditText>(R.id.EditUsernameRegis)
        var password = findViewById<EditText>(R.id.EditPasswordRegis)
        var cardUsername = findViewById<CardView>(R.id.cardUsernameRegis)
        var cardpassword = findViewById<CardView>(R.id.cardPasswordRegis)

        var button = findViewById<Button>(R.id.BtnRegis)
        var footer1 = findViewById<TextView>(R.id.TextAlreadyRegis)
        var footer2 = findViewById<TextView>(R.id.TextLogin)


        footer2.setOnClickListener {
            @Suppress("UNCHECKED_CAST")
            val pairs = arrayOf<Pair<View, String>>(
                Pair(title, "title_morph"),
                Pair(icon, "image_morph"),
                Pair(cardUsername, "username_morph"),
                Pair(cardpassword, "password_morph"),
                Pair(button, "button_morph"),
                Pair(footer1, "footer_morph_1"),
                Pair(footer2, "footer_morph_2")
            )
            val options = ActivityOptionsCompat.makeSceneTransitionAnimation(
                this,
                *pairs
            )

            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent, options.toBundle())
        }
    }
}
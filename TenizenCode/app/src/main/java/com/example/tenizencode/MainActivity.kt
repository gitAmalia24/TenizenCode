package com.example.tenizencode

import android.app.ActivityOptions
import android.content.Intent
import android.os.Bundle
import android.provider.MediaStore.Images
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.concurrent.thread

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


        Thread {
            try {

                Thread.sleep(5000)
            } catch (e: InterruptedException){

            } finally {

                runOnUiThread {

                    val elemen = findViewById<ImageView>(R.id.imageView2)
                    val intent = Intent(this, LoginActivity::class.java)


                    val options = ActivityOptions.makeSceneTransitionAnimation(
                        this,
                        elemen,
                        "login_transition"
                    )

                    startActivity(intent, options.toBundle())
                    finish()
                }
            }
        }.start()
    }
}
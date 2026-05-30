package com.example.gardenapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnLemon = findViewById<Button>(R.id.btnLemon)
        val btnOrange = findViewById<Button>(R.id.btnOrange)
        val btnFig = findViewById<Button>(R.id.btnFig)
        val btnBerry = findViewById<Button>(R.id.btnBerry)

        // レモンボタン：次の画面に「Lemon」という文字を渡す
        btnLemon.setOnClickListener {
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("PLANT_NAME", "Lemon")
            startActivity(intent)
        }

        // オレンジボタン：次の画面に「Orange」という文字を渡す
        btnOrange.setOnClickListener {
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("PLANT_NAME", "Orange")
            startActivity(intent)
        }

        // イチジクボタン：次の画面に「Fig」という文字を渡す
        btnFig.setOnClickListener {
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("PLANT_NAME", "Fig")
            startActivity(intent)
        }

        // ベリーボタン：次の画面に「Berry」という文字を渡す
        btnBerry.setOnClickListener {
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("PLANT_NAME", "Berry")
            startActivity(intent)
        }
    }
}
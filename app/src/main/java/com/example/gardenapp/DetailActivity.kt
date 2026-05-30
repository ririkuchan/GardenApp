package com.example.gardenapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // 前の画面からバトン（植物の英語名）を受け取る
        val plantName = intent.getStringExtra("PLANT_NAME") ?: "Unknown"

        // 英語名に合わせて、表示する解説文を切り替える
        val (titleName, careInstructions) = when (plantName) {
            "Lemon" -> Pair(
                "Lemon Tree 🍋",
                "【Watering】\nWater thoroughly when the soil surface feels dry.\n\n【Care Tips】\nThrives in full sunlight. Protect from frost and strong cold winds during winter."
            )
            "Orange" -> Pair(
                "Orange Tree 🍊",
                "【Watering】\nFairly drought-tolerant, but requires consistent watering when fruit is developing.\n\n【Care Tips】\nPrune in spring to improve airflow and ensure sunlight reaches the inner branches."
            )
            "Fig" -> Pair(
                "Fig Tree 🪵",
                "【Watering】\nEnjoys plenty of water. Water deeply and daily during hot summer days.\n\n【Care Tips】\nDelicious fruits ripen in autumn. Use netting to protect your harvest from birds."
            )
            "Berry" -> Pair(
                "Berry Bush 🫐",
                "【Watering】\nPrefers consistently moist, well-drained soil. Avoid letting the roots dry out completely.\n\n【Care Tips】\nThrives best in acidic soil. Harvest berries promptly once they ripen."
            )
            else -> Pair("Unknown Plant", "No care instructions available.")
        }

        // 新しいデザインファイルの TextView を探す
        val tvPlantTitle = findViewById<TextView>(R.id.tvPlantTitle)
        val tvCareInstructions = findViewById<TextView>(R.id.tvCareInstructions)

        // それぞれの場所にデータをセットする
        tvPlantTitle.text = titleName
        tvCareInstructions.text = careInstructions
    }
}
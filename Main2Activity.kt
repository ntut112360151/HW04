package com.example.chapter04

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class Main2Activity : AppCompatActivity() {

    private lateinit var btnBack: Button
    private lateinit var tvOrder: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        btnBack = findViewById(R.id.btn_back)
        tvOrder = findViewById(R.id.tv_order)

        // 接收從 MainActivity 傳來的資料
        val bundle = intent.extras
        val drinkName = bundle?.getString("drinkName", "N/A")
        val sugarLevel = bundle?.getString("sugarLevel", "N/A")
        val iceLevel = bundle?.getString("iceLevel", "N/A")

        // 將訂單資料顯示在 TextView
        tvOrder.text = "飲料: $drinkName\n\n甜度: $sugarLevel\n\n冰塊: $iceLevel"

        // 設定返回按鈕的點擊事件
        btnBack.setOnClickListener {
            val intent = Intent()
            val bundle = Bundle()

            // 將訂單資料放回 Bundle，準備傳回 MainActivity
            bundle.putString("drinkName", drinkName)
            bundle.putString("sugarLevel", sugarLevel)
            bundle.putString("iceLevel", iceLevel)
            intent.putExtras(bundle)

            // 設定返回結果為 RESULT_OK，並附上 Intent
            setResult(Activity.RESULT_OK, intent)

            // 關閉 Main2Activity
            finish()
        }
    }
}
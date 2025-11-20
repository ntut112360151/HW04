package com.example.chapter04

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts

class MainActivity : AppCompatActivity() {

    private lateinit var btnSend: Button
    private lateinit var edDrink: EditText
    private lateinit var rgSugar: RadioGroup
    private lateinit var rgIce: RadioGroup
    private lateinit var tvResult: TextView

    // 處理從 Main2Activity 返回的結果
    private val activityResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val data = result.data
                val drinkName = data?.getStringExtra("drinkName")
                val iceLevel = data?.getStringExtra("iceLevel")
                val sugarLevel = data?.getStringExtra("sugarLevel")

                // 將結果顯示在 tvResult 上
                tvResult.text = "飲料: $drinkName\n甜度: $sugarLevel\n冰塊: $iceLevel"
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 綁定元件
        btnSend = findViewById(R.id.btn_send)
        edDrink = findViewById(R.id.ed_drink)
        rgSugar = findViewById(R.id.radioGroup_sugar)
        rgIce = findViewById(R.id.radioGroup_ice)
        tvResult = findViewById(R.id.tv_result) // 用於顯示返回的結果

        // 設定按鈕點擊事件
        btnSend.setOnClickListener {
            // 獲取飲料名稱
            val drinkName = edDrink.text.toString()

            // 獲取甜度
            val sugarId = rgSugar.checkedRadioButtonId
            val sugarLevel = when (sugarId) {
                R.id.radio_no_sugar -> "無糖"
                R.id.radio_less_sugar -> "少糖"
                R.id.radio_half_sugar -> "半糖"
                R.id.radio_full_sugar -> "全糖"
                else -> "無糖"
            }

            // 獲取冰塊
            val iceId = rgIce.checkedRadioButtonId
            val iceLevel = when (iceId) {
                R.id.radio_no_ice -> "去冰"
                R.id.radio_less_ice -> "少冰"
                R.id.radio_normal_ice -> "正常冰"
                else -> "去冰"
            }

            // 準備 Intent 和 Bundle 來傳遞資料
            val intent = Intent(this, Main2Activity::class.java)
            val bundle = Bundle()
            bundle.putString("drinkName", drinkName)
            bundle.putString("sugarLevel", sugarLevel)
            bundle.putString("iceLevel", iceLevel)
            intent.putExtras(bundle)

            // 啟動 Main2Activity 並等待結果
            activityResultLauncher.launch(intent)
        }
    }
}
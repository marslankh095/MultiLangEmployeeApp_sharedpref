package com.sameh.postnotificationwithworkmanager

import android.content.Intent
import android.os.Bundle
import android.widget.Button

class LanguageActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_language)

        val btnEnglish = findViewById<Button>(R.id.btnEnglish)
        val btnUrdu = findViewById<Button>(R.id.btnUrdu)

        btnEnglish.setOnClickListener {
            PrefManager.saveLanguage(this, "en")
            restartApp()
        }

        btnUrdu.setOnClickListener {
            PrefManager.saveLanguage(this, "ur")
            restartApp()
        }
    }

    private fun restartApp() {
        val intent = Intent(this, Main::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
    }
}

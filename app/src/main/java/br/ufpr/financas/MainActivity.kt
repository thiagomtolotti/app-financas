package br.ufpr.financas

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

val transactions = mutableListOf<Transaction>()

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
    }

    fun exit(view: View) {
        finish()
    }

    fun redirectToRegisterOperation(view: View) {
        val intent: Intent = Intent(this, RegisterOperationActivity::class.java)

        startActivity(intent)
    }

    fun redirectToExtract(view: View) {
        val intent: Intent = Intent(this, ExtractActivity::class.java)

        startActivity(intent)
    }
}
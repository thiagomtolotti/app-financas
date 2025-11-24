package br.ufpr.financas

import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ExtractActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_extract)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val arrayAdapter: TransactionAdapter = TransactionAdapter(this,  transactions)

        val listView = findViewById<ListView>(R.id.listView)
        listView.adapter = arrayAdapter

        val emptyStateComponent = findViewById<TextView>(R.id.emptyState)
        emptyStateComponent.visibility = if (transactions.isEmpty()) View.VISIBLE else View.INVISIBLE
    }
}
package br.ufpr.financas

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.RadioButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RegisterOperationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register_operation)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun register(view: View) {
        val valueInput = findViewById<EditText>(R.id.value)
        val descriptionInput = findViewById<EditText>(R.id.description)
        val isRevenueButton = findViewById<RadioButton>(R.id.revenueRadioButton)

        val value = valueInput.text.toString().toDouble()
        val description = descriptionInput.text.toString()
        val isRevenue = isRevenueButton.isChecked

        val transaction = Transaction(isRevenue, value, description)

        transactions.add(transaction)
        Toast.makeText(this, "Transação adicionada com sucesso!", Toast.LENGTH_SHORT).show()
        finish()
    }
}
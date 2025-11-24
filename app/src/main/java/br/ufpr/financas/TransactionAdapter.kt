package br.ufpr.financas

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import br.ufpr.financas.Transaction

class TransactionAdapter(
    context: Context,
    private val items: List<Transaction>
) : ArrayAdapter<Transaction>(context, 0, items) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.transaction_row, parent, false)

        val item = items[position]

        val txtDescription = view.findViewById<TextView>(R.id.txtDescription)
        val txtType = view.findViewById<TextView>(R.id.txtType)
        val txtAmount = view.findViewById<TextView>(R.id.txtAmount)

        txtDescription.text = item.description
        txtType.text = if (item.isRevenue) "Entrada" else "Saída"
        txtAmount.text = "R$ %.2f".format(item.value)

        return view
    }
}

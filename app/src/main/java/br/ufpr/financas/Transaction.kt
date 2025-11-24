package br.ufpr.financas

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Transaction(
   val isRevenue: Boolean,
   val value: Double,
   val description: String,
): Parcelable

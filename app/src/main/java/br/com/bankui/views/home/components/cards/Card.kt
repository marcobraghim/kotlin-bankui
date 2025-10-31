package br.com.bankui.views.home.components.cards

import androidx.compose.ui.graphics.Brush

data class Card(
  val type: String,
  val number: String,
  val name: String,
  val balance: Double,
  val color: Brush
)
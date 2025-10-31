package br.com.bankui.views.home.components.cards

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.bankui.ui.theme.BlueEnd
import br.com.bankui.ui.theme.BlueStart
import br.com.bankui.ui.theme.GreenEnd
import br.com.bankui.ui.theme.GreenStart
import br.com.bankui.ui.theme.OrangeEnd
import br.com.bankui.ui.theme.OrangeStart
import br.com.bankui.ui.theme.PurpleEnd
import br.com.bankui.ui.theme.PurpleStart

val cards = listOf<Card>(
  Card(type = "VISA", number = "1234", name = "Business", balance = 1234.565, color = getGradient(PurpleStart, PurpleEnd)),
  Card(type = "MASTER", number = "4321", name = "Personal", balance = 15.4, color = getGradient(BlueStart, BlueEnd)),
  Card(type = "VISA", number = "9876", name = "Savings", balance = 654.5, color = getGradient(OrangeStart, OrangeEnd)),
  Card(type = "VISA", number = "6548", name = "Trips", balance = 488.78, color = getGradient(GreenStart, GreenEnd)),
)

fun getGradient(startColor: Color, endColor: Color): Brush {
  return Brush.horizontalGradient(colors = listOf(startColor, endColor))
}

@Preview(showBackground = true)
@Composable
fun CardsSection() {
  LazyRow() {
    items(cards.size) { index ->
      CardItem(index)
    }
  }
}

@Composable
fun CardItem(index: Int) {
  val card = cards[index]
  val lastItemPaddingEnd = if (index == cards.size -1) 16.dp else 0.dp

  Box(
    modifier = Modifier
      .padding(start = 16.dp, end = lastItemPaddingEnd)
  ) {
    Column(
      modifier = Modifier
        .clip(RoundedCornerShape(25.dp))
        .background(card.color)
        .width(250.dp)
        .height(160.dp)
        .clickable {}
        .padding(vertical = 12.dp, horizontal = 16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
      Text(
        card.type,
        color = Color.White,
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold
      )
      Text(
        card.name,
        color = Color.White,
        fontSize = 17.sp,
        fontWeight = FontWeight.Bold
      )
    }
  }
}
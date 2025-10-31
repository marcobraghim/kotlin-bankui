package br.com.bankui.views.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.bankui.views.home.components.bottomnavigation.BottomNavigationBar
import br.com.bankui.views.home.components.cards.CardsSection
import br.com.bankui.views.home.components.wallet.WalletSection

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
  Scaffold(
    modifier = modifier,
    bottomBar = {
      BottomNavigationBar()
    }
  ) { paddingValues ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(paddingValues)
    ) {
      WalletSection()
      CardsSection()
      Spacer(modifier = Modifier.height(16.dp))
//    FinanceSection()
//    CurrenciesSection()
    }
  }
}

@Composable
private fun SetBarColor(color: Color) {
  println("SetBarColor deprecated")
//  val systemUiController = rememberSystemUiController()
//  SideEffect {
//    systemUiController.setSystemBarsColor(color = color)
//  }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
  HomeScreen()
}

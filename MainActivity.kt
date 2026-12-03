package com.tr.analyzer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var selectedMarket by remember { mutableStateOf("EUR/USD") }
            var selectedTimeframe by remember { mutableStateOf("5m") }
            var statusText by remember { mutableStateOf("WAIT (NO TRADE)") }

            androidx.compose.material3.Surface(
                color = androidx.compose.ui.graphics.Color(0xFF0A0E14),
                modifier = androidx.compose.ui.Modifier.fillMaxSize()
            ) {
                androidx.compose.foundation.layout.Column(
                    modifier = androidx.compose.ui.Modifier.padding(20.dp),
                    verticalArrangement = androidx.compose.foundation.layout.spacedBy(12.dp)
                ) {
                    androidx.compose.material3.Text(
                        text = "TR",
                        color = androidx.compose.ui.graphics.Color(0xFF00E676),
                        fontSize = androidx.compose.ui.unit.sp(28)
                    )
                    androidx.compose.material3.Text(
                        text = "TR AI Trading Analyzer",
                        color = androidx.compose.ui.graphics.Color.White
                    )
                    androidx.compose.material3.Text(
                        text = "Market: $selectedMarket ($selectedTimeframe)",
                        color = androidx.compose.ui.graphics.Color.LightGray
                    )
                    androidx.compose.material3.Text(
                        text = "Signal: $statusText",
                        color = androidx.compose.ui.graphics.Color(0xFFFFB300)
                    )
                    androidx.compose.material3.Button(
                        onClick = {
                            selectedMarket = if (selectedMarket == "EUR/USD") "BTC/USD" else "EUR/USD"
                            statusText = "WAIT (Add Live Market API)"
                        }
                    ) {
                        androidx.compose.material3.Text("Switch Market & Analyze")
                    }
                }
            }
        }
    }
}

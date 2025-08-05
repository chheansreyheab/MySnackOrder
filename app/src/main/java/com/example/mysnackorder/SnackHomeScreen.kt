package com.example.mysnackorder

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mysnackorder.model.Snacks


val sampleSnacks = listOf(
    Snacks(1, "Chips", "Crunchy potato chips"),
    Snacks(2, "Cookies", "Chocolate chip cookies"),
    Snacks(3, "Soda", "Refreshing soda drink"),
    Snacks(4, "Popcorn", "Movie theater popcorn"),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SnackHomeScreen(
    onSnackClick: (Snacks) -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Snack Order") }
            )
        }
    ) { padding ->
        LazyColumn(
            contentPadding = padding,
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            items(sampleSnacks) { snack ->
                Card(
                    onClick = { onSnackClick(snack) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = snack.name, style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = snack.description)
                    }
                }
            }
        }
    }
}
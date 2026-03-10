package com.example.thirtydays

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.thirtydays.model.Datasource
import com.example.thirtydays.model.Tip
import com.example.thirtydays.ui.theme.ThirtyDaysTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ThirtyDaysTheme {
                ThirtyDaysApp()
            }
        }
    }
}

@Composable
fun ThirtyDaysApp() {
    Scaffold(
        topBar = { TopBar() }
    ) { innerPadding ->
        TipList(Datasource.tips, modifier = Modifier.padding(innerPadding))
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar() {
    TopAppBar(
        title = {
            Text(
                text = "30 days of Wellness",
                style = MaterialTheme.typography.displayLarge
            )
        },
        modifier = Modifier.fillMaxWidth()
            .background(MaterialTheme.colorScheme.primaryContainer)
    )
}


@Composable
fun TipList(tips: List<Tip>, modifier: Modifier) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
            .padding(top = 100.dp)
    ) {
        items(tips) { item ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp) // Padding around each item
            ) {
                TipComposable(item.day, item.title, item.image, item.body)
                Spacer(modifier = Modifier.height(8.dp)) // Gap between items
            }
        }
    }
}


@Composable
fun TipComposable(day: Int, title: String, image: Int, body: String) {
    var isExpanded by remember { mutableStateOf(false) }

    Surface(
        color = MaterialTheme.colorScheme.primaryContainer
    ) {
        Column(
            modifier = Modifier.padding(8.dp)
        ) {
            Text(
                text = "Day $day",
                fontSize = 12.sp
            )
            Text(
                text = title,
                fontSize = 20.sp
            )
            // Tap gesture to toggle the visibility of the body text
            Image(
                painter = painterResource(image),
                contentDescription = title,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { isExpanded = !isExpanded } // Toggle expansion
            )

            // The body text is wrapped with animateContentSize for smooth animation
            AnimatedVisibility(visible = isExpanded) {
                Text(
                    text = body,
                    modifier = Modifier
                        .animateContentSize() // Animate size changes
                        .padding(top = 4.dp) // Optional padding for better UI
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ThirtyDaysAppPreview() {
    ThirtyDaysTheme {
        ThirtyDaysApp()
    }
}
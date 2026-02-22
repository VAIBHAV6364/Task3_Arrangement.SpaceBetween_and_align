package com.example.task3_arrangementspacebetween_and_align

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {

                Text("SpaceBetween Example (Row Arrangement)")

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .background(Color.LightGray),
                    // Pushes children to the far edges
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(modifier = Modifier.size(40.dp).background(Color.Red))
                    Box(modifier = Modifier.size(40.dp).background(Color.Blue))
                }



                Spacer(modifier = Modifier.height(40.dp))

                Text("Align Example (Box Positioning)")

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp)
                        .background(Color.Gray)
                ) {
                    Text(
                        text = "Aligned Bottom End",
                        color = Color.White,
                        modifier = Modifier.align(Alignment.BottomEnd)
                    )
                }


            }
        }
    }
}
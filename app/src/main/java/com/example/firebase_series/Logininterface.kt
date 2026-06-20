package com.example.firebase_series

import android.R
import android.graphics.drawable.Icon
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.nio.file.WatchEvent
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Mic

@Preview(showSystemUi = true, showBackground = true)

@Composable
fun Loginscreen() {

    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally


    ) {Spacer(modifier = Modifier.padding(vertical = 10.dp))

        Row(
            modifier = Modifier
                .background(color = Color.White),
        ) {

            IconButton(
                onClick = {},

            ) {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = "Home Button"
                )
            }
            Spacer(modifier = Modifier.padding(horizontal = 90.dp))
            IconButton(
                onClick = {}
            ) {
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = "Home Button"
                )
            }
            IconButton(
                onClick = {}
            ) {
                Icon(
                    imageVector = Icons.Default.AddCircle,
                    contentDescription = "Home Button"
                )
            }
            IconButton(
                onClick = {}
            ) {
                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = "Home Button"
                )
            }


        }//first
        Spacer(modifier = Modifier.padding(vertical = 30.dp))
        Row(

        ) {
            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(color = Color(0xFF4285F4))) { // Blue
                        append("G")
                    }
                    withStyle(SpanStyle(color = Color(0xFFEA4335))) { // Red
                        append("o")
                    }
                    withStyle(SpanStyle(color = Color(0xFFFBBC05))) { // Yellow
                        append("o")
                    }
                    withStyle(SpanStyle(color = Color(0xFF4285F4))) { // Blue
                        append("g")
                    }
                    withStyle(SpanStyle(color = Color(0xFF34A853))) { // Green
                        append("l")
                    }
                    withStyle(SpanStyle(color = Color(0xFFEA4335))) { // Red
                        append("e")
                    }
                },
                fontSize = 60.sp,
                fontWeight = FontWeight.Bold
            )

        }//second
        Spacer(modifier = Modifier.padding(vertical = 20.dp))
        Row (
            modifier = Modifier.background(color = Color(0xFFFFFFFF)),
            verticalAlignment = Alignment.CenterVertically


        ){
            TextField(
                value = "",
                onValueChange = {},
                placeholder = {Text(text = "Search or type URL", fontSize = 20.sp)},
                shape = CircleShape,
                colors = TextFieldDefaults.colors(
                    cursorColor = Color.White,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent,
                    errorIndicatorColor = Color.Transparent

                ))

            IconButton(onClick = {},

        ) {
            Icon(imageVector = Icons.Default.PlayArrow,
                contentDescription = "mic")

        }
            IconButton(onClick = {},

                ) {
                Icon(imageVector = Icons.Default.Face,
                    contentDescription = "mic")

            }

        }//thirt
        Row(

        ) {
            Text(
               text = "",
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold
            )

        }



    }
    Box(

    ){
        Text(text = "laxman")
    }

}
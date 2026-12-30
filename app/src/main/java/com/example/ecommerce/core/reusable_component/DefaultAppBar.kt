package com.example.ecommerce.core.reusable_component

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ecommerce.R
import com.example.ecommerce.core.resources.primary

@Composable
fun DefaultAppBar() {

    var fieldValue by remember {
        mutableStateOf("")
    }
    Column() {
        Image(
            painter = painterResource(R.drawable.route_logo),
            contentDescription = null,
            modifier = Modifier.width(100.dp),
            contentScale = ContentScale.Crop
        )
        Spacer(Modifier.height(16.dp))
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                fieldValue,
                onValueChange = { value ->
                    fieldValue = value
                },
                prefix = {
                    Icon(painterResource(R.drawable.search), null)
                },
                placeholder = {
                    Text(
                        "What do you search far?",
                        fontWeight = FontWeight.W300,
                        fontSize = 14.sp, color = primary.copy(alpha = 0.6F)
                    )
                },
                modifier = Modifier
                    .weight(1F)
                    .border(
                        width = 1.dp,
                        color = primary,
                        shape = RoundedCornerShape(24.dp)
                    ),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,

                    )


            )
            Spacer(Modifier.width(8.dp))
            Image(painter = painterResource(R.drawable.cart), contentDescription = null)
        }
        Spacer(Modifier.height(24.dp))
    }
}
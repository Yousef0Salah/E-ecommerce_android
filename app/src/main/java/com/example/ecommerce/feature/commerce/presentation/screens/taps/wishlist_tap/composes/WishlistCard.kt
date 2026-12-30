package com.example.ecommerce.feature.commerce.presentation.screens.taps.wishlist_tap.composes

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.ecommerce.core.resources.primary
import com.example.ecommerce.feature.commerce.domain.entity.ProductEntity


@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun WishlistCard(
    product: ProductEntity, onRemoveClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(113.dp)
            .border(width = 1.dp, color = primary, shape = RoundedCornerShape(16.dp))
    ) {

        GlideImage(
            product.image,
            null,
            modifier = Modifier
                .size(120.dp, 113.dp)
                .border(width = 1.dp, color = primary, shape = RoundedCornerShape(16.dp))
                .clip(shape = RoundedCornerShape(16.dp)),
            contentScale = ContentScale.Crop
        )
        Spacer(Modifier.width(8.dp))
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .weight(1F)
                .padding(vertical = 8.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.SpaceAround
        ) {
            Text(
                product.title ?: "",
                color = Color(0xff06004f),
                fontSize = 18.sp,
                fontWeight = FontWeight.W500,
                overflow = TextOverflow.Ellipsis, maxLines = 2
            )

//            Text("Black color", color = Color(0xff06004f), fontSize = 14.sp)
            Row() {
                Text(
                    "EGP ${product.price}",
                    color = Color(0xff06004f),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.W500
                )
                Spacer(Modifier.width(4.dp))
                if (product.priceAfterDiscount != null) {

                    Text(
                        "EGP ${product.priceAfterDiscount}",
                        color = Color(0xff06004f).copy(alpha = 0.6F),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.W400,
                        textDecoration = TextDecoration.LineThrough
                    )
                }


            }
        }
        Column(
            horizontalAlignment = Alignment.End
        ) {
            IconButton(
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = Color.White,
                    contentColor = primary,
                ),
                onClick = onRemoveClick

            ) {
                Icon(
                    tint = primary,
                    painter = painterResource(com.example.ecommerce.R.drawable.love),
                    contentDescription = null,

                    )
            }
            TextButton(
                modifier = Modifier
                    .padding(8.dp)
                    .clip(shape = RoundedCornerShape(16.dp))
                    .background(color = primary),
                onClick = {}
            ) {
                Text(
                    "Add to cart", color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.W500
                )
            }
        }
    }
}
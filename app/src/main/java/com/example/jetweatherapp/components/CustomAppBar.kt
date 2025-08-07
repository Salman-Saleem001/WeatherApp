package com.example.jetweatherapp.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.PopupProperties
import com.example.jetweatherapp.R


@Preview
@ExperimentalMaterial3Api
@Composable
fun CustomAppBar(
    modifier: Modifier = Modifier,
    title: String = "London, UK",
    isMainScreen: Boolean = true,
    icon: ImageVector? = null,
    elevation: Dp = 4.dp,
    onSearchClick: () -> Unit = {},
    onBackClick: () -> Unit = {},
    onMenuItemClicked: (Int) -> Unit = {},
) {
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp
    var expanded by remember { mutableStateOf(false) }
    val list = listOf<Int>(R.string.favorite, R.string.about, R.string.settings)
    Card(
        elevation = CardDefaults.cardElevation(elevation),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.background
        ),
        modifier = modifier
            .padding(WindowInsets.statusBars.asPaddingValues())
            .shadow(
                elevation = 10.dp,
                shape = RoundedCornerShape(10.dp),
                clip = true,
                spotColor = if (isSystemInDarkTheme()) Color.LightGray else Color.Black,
//            ambientColor = Color.Gray
            )

    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            horizontalArrangement = if (icon == null) {
                Arrangement.Center
            } else {
                Arrangement.spacedBy(screenWidth / 3, alignment = Alignment.Start)
            },
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = "Weather Icon",
                    modifier = Modifier.clickable {
                        onBackClick()
                    }
                )
            }
            if (isMainScreen)
                Spacer(modifier = Modifier.weight(.12f))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center
            )
            if (isMainScreen) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search Icon",
                    modifier = Modifier
                        .weight(.09f)
                        .padding(start = 50.dp)
                        .clickable(
                            onClick = { onSearchClick() },
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() }
                        )
                )
                Spacer(modifier = Modifier.width(10.dp))
                Box {
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = "Weather Icon",
                        modifier = Modifier.clickable {
                            expanded = !expanded

                        }
                    )
                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false },
                        offset = DpOffset(x = (-10).dp, y = 0.dp),
                        properties = PopupProperties(
                            focusable = true,
                            dismissOnBackPress = true,
                            dismissOnClickOutside = true
                        ),
                    ) {
                        list.forEach { item ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        stringResource(item),
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                },
                                leadingIcon = {
                                    Icon(
                                        when (item) {
                                            R.string.favorite ->
                                                Icons.Outlined.FavoriteBorder

                                            R.string.about ->
                                                Icons.Outlined.Info

                                            else ->
                                                Icons.Outlined.Settings
                                        },
                                        contentDescription = null
                                    )
                                },
                                onClick = {
                                    onMenuItemClicked(item)
                                    expanded = false
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
package com.example.jetweatherapp.utils

import java.text.SimpleDateFormat
import java.util.*

fun formatDate(timeStamp: Long): String {
    val standardDateFormat= SimpleDateFormat("EEE,  MMM d", Locale.getDefault())
    val date = Date(timeStamp * 1000L)
    return standardDateFormat.format(date);
}

fun convertToTime(timeStamp: Long): String {
    val standardTimeFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
    val date = Date(timeStamp * 1000L)
    return standardTimeFormat.format(date)
}
fun formatDecimal(value: Double): String {
    return "%.0f".format(value)
}
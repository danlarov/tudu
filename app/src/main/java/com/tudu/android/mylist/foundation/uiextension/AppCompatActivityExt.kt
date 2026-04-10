package com.tudu.android.mylist.foundation.uiextension

import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.datepicker.MaterialDatePicker
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZoneOffset
import java.util.Calendar

private const val DATE_PICKER_TAG = "date_picker"

fun AppCompatActivity.showDatePicker(
    selection: LocalDate? = null,
    selectedDate: (LocalDate) -> Unit
) {
    val zoneId = ZoneId.ofOffset("UTC", ZoneOffset.UTC)
    val picker = MaterialDatePicker
        .Builder
        .datePicker()
        .apply {
            if (selection != null) {
                setSelection(selection.atStartOfDay(zoneId).toInstant().toEpochMilli())
            }
        }
        .build()

    picker.show(supportFragmentManager, DATE_PICKER_TAG)
    picker.addOnPositiveButtonClickListener {
        selectedDate(
            Instant
                .ofEpochMilli(it)
                .atZone(zoneId)
                .toLocalDate()
        )
    }
}

fun AppCompatActivity.showTimePicker(
    time: LocalTime? = null,
    selectedTime: (LocalTime) -> Unit
) {
    val calendar = Calendar.getInstance()
    val hour = time?.hour ?: calendar.get(Calendar.HOUR_OF_DAY)
    val minute = time?.minute ?: 0

    android.app.TimePickerDialog(
        this,
        { _: android.widget.TimePicker, hourOfDay: Int, min: Int ->
            selectedTime(LocalTime.of(hourOfDay, min))
        },
        hour,
        minute,
        true // 24-часовой формат
    ).show()
}
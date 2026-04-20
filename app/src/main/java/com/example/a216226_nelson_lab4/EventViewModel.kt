package com.example.a216226_nelson_lab4

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class EventViewModel : ViewModel() {

    var eventData = mutableStateOf(EventData())
        private set

    fun updateData(name: String, biodiversity: String, example: String) {
        eventData.value = EventData(name, biodiversity, example)
    }
}
package com.example.lab_week_11_a

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel

class PreferenceViewModel(
    private val wrapper: PreferenceWrapper
) : ViewModel() {

    fun saveText(text: String) {
        wrapper.saveText(text)
    }

    fun getText(): LiveData<String> {
        return wrapper.getText()
    }
}

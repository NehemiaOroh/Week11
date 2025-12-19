package com.example.lab_week_11_a

import android.content.Context
import android.net.Uri
import android.os.Environment
import androidx.core.content.FileProvider
import java.io.File   // ✅ FIX error "Unresolved reference File"

class FileHelper(private val context: Context) {

    fun getUriFromFile(file: File): Uri {
        return FileProvider.getUriForFile(
            context,
            "com.example.lab_week_11_a.camera",
            file
        )
    }

    fun getPicturesFolder() = Environment.DIRECTORY_PICTURES
    fun getVideosFolder() = Environment.DIRECTORY_MOVIES
}

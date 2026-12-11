package com.openclassrooms.notes

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Application class responsible for initializing Hilt.
 */
@HiltAndroidApp
class NotesApplication : Application()
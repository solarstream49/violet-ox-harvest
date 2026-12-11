package com.Qifrore4.Cinhul.core.di

import android.content.Context
import androidx.lifecycle.ViewModelProvider
import com.Qifrore4.Cinhul.data.local.ProgressPreferences
import com.Qifrore4.Cinhul.data.repository.ProgressRepositoryImpl
import com.Qifrore4.Cinhul.domain.repository.ProgressRepository

object ServiceLocator {

    private var applicationContext: Context? = null

    fun initialise(context: Context) {
        if (applicationContext == null) {
            applicationContext = context.applicationContext
        }
    }

    private val progress: ProgressRepository by lazy {
        ProgressRepositoryImpl(ProgressPreferences(requireNotNull(applicationContext)))
    }

    val viewModelFactory: ViewModelProvider.Factory by lazy { AppViewModelFactory(progress) }
}

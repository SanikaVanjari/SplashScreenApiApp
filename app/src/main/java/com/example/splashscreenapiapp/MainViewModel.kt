package com.example.splashscreenapiapp

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

class MainViewModel: ViewModel() {
    val _stayOnSplashScreen : MutableLiveData<Boolean> = MutableLiveData(true)
    val stayOnSplashScreen: LiveData<Boolean> = _stayOnSplashScreen

    init {
        viewModelScope.launch {
            delay(3000.milliseconds)
            _stayOnSplashScreen.postValue(false)
        }
    }
}
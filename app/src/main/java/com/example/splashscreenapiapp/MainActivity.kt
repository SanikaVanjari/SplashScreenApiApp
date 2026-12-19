package com.example.splashscreenapiapp

import android.animation.ObjectAnimator
import android.os.Bundle
import android.view.View
import android.view.animation.AnticipateInterpolator
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.animation.doOnEnd
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.splashscreen.SplashScreenViewProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.splashscreenapiapp.ui.theme.SplashScreenApiAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        splashScreen.setOnExitAnimationListener { splashScreenViewProvider ->
            val splashScreenView = splashScreenViewProvider.view
            // Create your custom animation.
            val slideUp = ObjectAnimator.ofFloat(
                splashScreenView,
                View.TRANSLATION_Y,
                0f,
                -splashScreenView.height.toFloat()
            )
            slideUp.interpolator = AnticipateInterpolator()
//            slideUp.duration = 200L //hardcoding
            slideUp.duration = calculateRemainingDuration(splashScreenViewProvider) // better approach

            // Call SplashScreenViewProvider.remove at the end of your custom
            // animation.
            slideUp.doOnEnd { splashScreenViewProvider.remove() }

            // Run your animation.
            slideUp.start()
        }
        enableEdgeToEdge()
        setContent {
            SplashScreenApiAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SplashScreenApiAppTheme {
        Greeting("Android")
    }
}

fun calculateRemainingDuration(splashScreenViewProvider: SplashScreenViewProvider): Long {
    // [START android_compose_splash_screen_remaining_duration]
    // Get the duration of the animated vector drawable.
    val animationDuration = splashScreenViewProvider.iconAnimationDurationMillis
    // Get the start time of the animation, in milliseconds since the epoch.
    val animationStart = splashScreenViewProvider.iconAnimationStartMillis
    // Calculate the remaining duration of the animation.
    val remainingDuration =
        (animationDuration - (System.currentTimeMillis() - animationStart))
            .coerceAtLeast(0L)
    // [END android_compose_splash_screen_remaining_duration]
    return remainingDuration
}
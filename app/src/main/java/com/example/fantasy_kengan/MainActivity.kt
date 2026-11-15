package com.example.fantasy_kengan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.fantasy_kengan.navigation.Navigation
import com.example.fantasy_kengan.ui.theme.KenganFantasyTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            KenganFantasyTheme {
                Navigation()
            }
        }
    }
}
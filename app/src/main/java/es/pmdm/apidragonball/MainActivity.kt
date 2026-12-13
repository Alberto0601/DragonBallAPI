package es.pmdm.apidragonball

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import es.pmdm.apidragonball.presentation.screen.DragonBallScreen
import es.pmdm.apidragonball.presentation.viewmodel.DragonBallViewModel
import es.pmdm.apidragonball.ui.theme.ApiDragonBallTheme

class MainActivity : ComponentActivity() {

    private val viewModel: DragonBallViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ApiDragonBallTheme {
                DragonBallScreen(viewModel)
            }
        }
    }
}

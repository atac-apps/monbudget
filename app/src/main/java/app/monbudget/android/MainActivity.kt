package app.monbudget.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import app.monbudget.android.ui.BudgetViewModel
import app.monbudget.android.ui.navigation.RacineMonBudget
import app.monbudget.android.ui.theme.MonBudgetTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        val splash = installSplashScreen()
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        // L'écran de démarrage reste affiché tant que le profil n'est pas relu du
        // disque : cela évite de montrer un tableau de bord vide pendant un instant.
        var pret = false
        splash.setKeepOnScreenCondition { !pret }

        setContent {
            val vm: BudgetViewModel = viewModel(factory = BudgetViewModel.Fabrique)
            val etat by vm.etat.collectAsStateWithLifecycle()
            SideEffect { pret = etat.pret }

            LifecycleResumeEffect(Unit) {
                vm.reprendre()
                onPauseOrDispose { }
            }

            MonBudgetTheme(preference = etat.theme, langue = etat.langue) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    RacineMonBudget(vm)
                }
            }
        }
    }
}

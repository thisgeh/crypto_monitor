package thisgeh.com.github.crypto_monitor

import androidx.compose.material3.Surface
import androidx.activity.viewModels
import thisgeh.com.github.crypto_monitor.ui.theme.screens.CryptoMonitorScreen
import thisgeh.com.github.crypto_monitor.viewmodel.CryptoViewModel
import android.os.Bundle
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
import thisgeh.com.github.crypto_monitor.ui.theme.Crypto_monitorTheme

class MainActivity : ComponentActivity() {
    private val viewModel: CryptoViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Crypto_monitorTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CryptoMonitorScreen(viewModel = viewModel)
                }
            }
        }
    }
}
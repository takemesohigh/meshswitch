package dev.meshswitch

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {

    private val repository = ProfileRepository()
    private val factory = MainViewModelFactory(repository)

    private val viewModel: MainViewModel by viewModels { factory }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                MainScreen(
                    viewModel = viewModel,
                    onOpenApp = { profile ->
                        openProfileApp(this, profile)
                    }
                )
            }
        }
    }

    private fun openProfileApp(context: Context, profile: MeshProfile) {
        val packageName = profile.packageName

        if (packageName.isNullOrBlank()) {
            Toast.makeText(
                context,
                "${profile.name} has no package name configured yet",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val launchIntent = context.packageManager.getLaunchIntentForPackage(packageName)

        if (launchIntent != null) {
            context.startActivity(launchIntent)
        } else {
            openPlayStore(context, packageName)
        }
    }

    private fun openPlayStore(context: Context, packageName: String) {
        val playIntent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("market://details?id=$packageName")
        )

        if (playIntent.resolveActivity(context.packageManager) != null) {
            context.startActivity(playIntent)
        } else {
            val webIntent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://play.google.com/store/apps/details?id=$packageName")
            )
            context.startActivity(webIntent)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    viewModel: MainViewModel,
    onOpenApp: (MeshProfile) -> Unit
) {
    val profiles by viewModel.profiles.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("MeshSwitch")
                }
            )
        }
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            item {
                Text(
                    text = "Mesh VPN Profiles",
                    style = MaterialTheme.typography.titleMedium
                )
            }

            item { EngineBridgeTest() }

            items(profiles) { profile ->
                ProfileCard(
                    profile = profile,
                    onOpen = {
                        onOpenApp(profile)
                    }
                )
            }
        }
    }
}

@Composable
fun ProfileCard(
    profile: MeshProfile,
    onOpen: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        androidx.compose.foundation.layout.Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = profile.name,
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = "Backend: ${profile.backendType.label}"
            )

            Text(
                text = "Package: ${profile.packageName ?: "not set"}"
            )

            Button(onClick = onOpen) {
                Text("Open app")
            }
        }
    }
}

@Composable
fun EngineBridgeTest() {
    val context = LocalContext.current
    Button(onClick = {
        val version = engine.Engine.version()
        Toast.makeText(context, version, Toast.LENGTH_SHORT).show()
    }) {
        Text("Ping Go engine")
    }
}
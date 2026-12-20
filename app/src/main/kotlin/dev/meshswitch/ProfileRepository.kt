package dev.meshswitch

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ProfileRepository {

    private val _profiles = MutableStateFlow(
        listOf(
            MeshProfile(
                name = "Tailscale Personal",
                backendType = BackendType.TAILSCALE,
                packageName = "com.tailscale.ipn",
                notes = "Official Tailscale app"
            ),
            MeshProfile(
                name = "NetBird Cloud",
                backendType = BackendType.NETBIRD,
                packageName = null,
                notes = "Package name not configured yet"
            )
        )
    )

    val profiles: StateFlow<List<MeshProfile>> = _profiles.asStateFlow()

    fun addProfile(profile: MeshProfile) {
        _profiles.update { current ->
            current + profile
        }
    }
}
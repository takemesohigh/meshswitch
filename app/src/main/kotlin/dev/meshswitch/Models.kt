package dev.meshswitch

import java.util.UUID

enum class BackendType(val label: String) {
    TAILSCALE("Tailscale"),
    NETBIRD("NetBird"),
    HEADSCALE("Headscale")
}

data class MeshProfile(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val backendType: BackendType,
    val packageName: String? = null,
    val notes: String? = null
)
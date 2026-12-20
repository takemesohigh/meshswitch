package engine

import (
	"fmt"
	"log"

	_ "tailscale.com/tsnet"                          // Tailscale's official embedding library
	_ "github.com/netbirdio/netbird/client/android" // NetBird's gomobile surface (android-only)
)

// SocketProtector is implemented on the Kotlin side (VpnService.protect)
type SocketProtector interface {
	Protect(fd int) bool
}

// Start is called from Kotlin after VpnService.Builder.establish()
func Start(tunFd int, protector SocketProtector) error {
	log.Println("DualMesh Engine: Starting...")
	fmt.Printf("DualMesh Engine: Received TUN FD: %d\n", tunFd)
	return nil
}

// Stop tears down the engines
func Stop() {
	log.Println("DualMesh Engine: Stopping...")
}

// Version lets the Kotlin side verify the Go bridge is alive
func Version() string {
	return "dualmesh-engine v0.0.1"
}
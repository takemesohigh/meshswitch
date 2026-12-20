package engine

import (
	"fmt"
	"log"
	
	// We import these just to force Go to download them for now
	_ "github.com/netbirdio/netbird/client/internal"
	_ "tailscale.com/ipn"
)

// SocketProtector is implemented by Kotlin's VpnService
type SocketProtector interface {
	Protect(fd int) bool
}

// Start is called by Kotlin
func Start(tunFd int, protector SocketProtector) error {
	log.Println("DualMesh Engine: Starting...")
	fmt.Printf("DualMesh Engine: Received TUN FD: %d\n", tunFd)
	return nil
}

// Stop tears down the engines
func Stop() {
	log.Println("DualMesh Engine: Stopping...")
}

package engine

import (
	"fmt"
	"log"

	_ "tailscale.com/tsnet"                          // Tailscale's official embedding library
	_ "github.com/netbirdio/netbird/client/android" // NetBird's gomobile surface (android-only)
)

type SocketProtector interface {
	Protect(fd int) bool
}

func Start(tunFd int, protector SocketProtector) error {
	log.Println("DualMesh Engine: Starting...")
	fmt.Printf("DualMesh Engine: Received TUN FD: %d\n", tunFd)
	return nil
}

func Stop() {
	log.Println("DualMesh Engine: Stopping...")
}
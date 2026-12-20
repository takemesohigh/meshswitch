# DualMesh VPN — Go engine build
# Run from Linux/WSL/Codespaces/CI (not native Windows).
# NOTE: recipe lines MUST start with a real TAB, not spaces.

ANDROID_API := 23
TARGETS     := android/arm,android/arm64
OUT_DIR     := ../app/libs
AAR         := $(OUT_DIR)/engine.aar
SOURCES_JAR := $(OUT_DIR)/engine-sources.jar

# -checklinkname=0: required by netbird client/android (go:linkname into os
# internals). Same flag NetBird's official Android CI uses.
# Optional: add -javapkg=dev.meshswitch.gomobile to namespace the Java classes.
LDFLAGS     := -s -w -checklinkname=0

.DEFAULT_GOAL := build
.PHONY: init tidy check build clean

init:
	go install golang.org/x/mobile/cmd/gomobile@latest
	go install golang.org/x/mobile/cmd/gobind@latest
	gomobile init

tidy:
	go mod tidy

check:
	GOOS=android GOARCH=arm64 CGO_ENABLED=0 go build ./...

build: tidy
	@if [ -z "$$ANDROID_NDK_HOME" ]; then \
		echo "ERROR: ANDROID_NDK_HOME is not set (needed for gomobile)."; \
		echo "Example: export ANDROID_NDK_HOME=/path/to/android-ndk-r27c"; \
		exit 1; \
	fi
	@mkdir -p $(OUT_DIR)
	CGO_ENABLED=1 gomobile bind \
		-v \
		-target=$(TARGETS) \
		-androidapi=$(ANDROID_API) \
		-ldflags="$(LDFLAGS)" \
		-o $(AAR) \
		.
	@echo "Done: $(AAR)"

clean:
	rm -f $(AAR) $(SOURCES_JAR)
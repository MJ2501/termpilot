package io.github.mj2501.termpilot;

import io.github.mj2501.termpilot.platform.PlatformDetector;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.api.condition.DisabledOnOs;
import org.junit.jupiter.api.condition.OS;
import static org.junit.jupiter.api.Assertions.*;

class PlatformDetectorTest {
    private final PlatformDetector detector = new PlatformDetector();

    @Test
    void windowsCommandProcessorIsNotNecessarilyTheParent(@TempDir Path dir) throws Exception {
        Files.createFile(dir.resolve("mvn.cmd"));
        var env = Map.of("ComSpec", "C:\\Windows\\System32\\cmd.exe", "PATH", dir.toString());
        var snapshot = detector.detect("Windows 11", "amd64", env::get, "PWSH.EXE");
        assertEquals("windows", snapshot.os());
        assertEquals("x86_64", snapshot.architecture());
        assertEquals("cmd", snapshot.configuredShell());
        assertEquals("pwsh", snapshot.invokingShell());
        assertTrue(snapshot.tools().get("mvn"));
        assertFalse(snapshot.tools().get("java"));
    }

    @Test
    void macDoesNotGuessParentFromConfiguration() {
        var snapshot = detector.detect("Mac OS X", "arm64", Map.of("SHELL", "/bin/zsh")::get, "/bin/ide");
        assertEquals("macos", snapshot.os());
        assertEquals("aarch64", snapshot.architecture());
        assertEquals("zsh", snapshot.configuredShell());
        assertEquals("unknown", snapshot.invokingShell());
        assertFalse(snapshot.tools().containsValue(true));
    }

    @Test
    void unknownValuesAreNotEchoed() {
        var snapshot = detector.detect("other", "other", key -> null, "bash\n");
        assertEquals("unknown", snapshot.os());
        assertEquals("unknown", snapshot.architecture());
        assertEquals("unknown", snapshot.configuredShell());
        assertEquals("unknown", snapshot.invokingShell());
        assertThrows(UnsupportedOperationException.class, () -> snapshot.tools().clear());
    }

    @Test
    @DisabledOnOs(OS.WINDOWS)
    void boundedLookupNeverLaunchesTools(@TempDir Path dir) throws Exception {
        Path git = Files.writeString(dir.resolve("git"), "#!/bin/sh\n: > \"$0.started\"\n");
        assertTrue(git.toFile().setExecutable(true));
        Files.createFile(dir.resolve("node"));
        var snapshot = detector.detect("Linux", "amd64", Map.of("PATH", dir.toString())::get, "/bin/bash");
        assertTrue(snapshot.tools().get("git"));
        assertFalse(snapshot.tools().get("node"));
        assertFalse(Files.exists(dir.resolve("git.started")));
        var beyondLimit = Map.of("PATH", "relative:".repeat(64) + dir);
        assertFalse(detector.detect("Linux", "amd64", beyondLimit::get, "").tools().get("git"));
    }
}

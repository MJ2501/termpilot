package io.github.mj2501.termpilot;

import com.google.gson.JsonParser;
import io.github.mj2501.termpilot.platform.PlatformDetector;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Map;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CliTest {
    private final StringWriter out = new StringWriter();
    private final StringWriter err = new StringWriter();

    private int run(String... args) {
        return TermPilot.cli(() -> {
            assertEquals("context", args[0]);
            return new PlatformDetector().detect("Linux", "amd64", Map.of("SHELL", "/bin/bash")::get, "");
        }).setOut(new PrintWriter(out, true)).setErr(new PrintWriter(err, true)).execute(args);
    }

    @Test
    void helpAndVersionDoNotInspect() {
        assertEquals(0, run("--help"));
        assertTrue(out.toString().contains("context"));
        assertEquals(0, run("--version"));
        assertTrue(out.toString().contains("TermPilot 0.1.0"));
    }

    @Test
    void invalidInputIsNotEchoed() {
        assertEquals(2, run("--invalid"));
        assertTrue(err.toString().contains("--help"));
        assertFalse(err.toString().contains("--invalid"));
        assertEquals("", out.toString());
    }

    @Test
    void readableContext() {
        assertEquals(0, run("context"));
        assertTrue(out.toString().contains("Configured shell: bash"));
        assertTrue(out.toString().contains("git: not found"));
    }

    @Test
    void machineReadableContext() {
        assertEquals(0, run("context", "--json"));
        var json = JsonParser.parseString(out.toString()).getAsJsonObject();
        assertEquals("linux", json.get("os").getAsString());
        assertEquals("unknown", json.get("invokingShell").getAsString());
        assertTrue(json.getAsJsonObject("tools").getAsJsonPrimitive("git").isBoolean());
        assertFalse(out.toString().contains("/bin"));
        assertEquals("", err.toString());
    }
}

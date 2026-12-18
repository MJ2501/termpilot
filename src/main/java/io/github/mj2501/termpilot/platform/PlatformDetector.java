package io.github.mj2501.termpilot.platform;

import io.github.mj2501.termpilot.context.EnvironmentSnapshot;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.*;

public final class PlatformDetector {
    private static final List<String> TOOLS = List.of("git", "java", "mvn", "python", "python3", "node");
    private static final Set<String> SHELLS = Set.of("bash", "sh", "zsh", "fish", "dash", "ksh",
            "cmd", "powershell", "pwsh");

    public EnvironmentSnapshot current() {
        String parent = ProcessHandle.current().parent()
                .flatMap(process -> process.info().command()).orElse("");
        return detect(System.getProperty("os.name"), System.getProperty("os.arch"),
                System::getenv, parent);
    }

    public EnvironmentSnapshot detect(String osName, String arch,
                                      java.util.function.Function<String, String> env, String parent) {
        String name = osName.toLowerCase(Locale.ROOT);
        String os = name.startsWith("windows") ? "windows"
                : name.equals("linux") ? "linux"
                : name.equals("mac os x") || name.equals("darwin") ? "macos" : "unknown";
        boolean windows = os.equals("windows");
        String architecture = switch (arch.toLowerCase(Locale.ROOT)) {
            case "amd64", "x86_64" -> "x86_64";
            case "arm64", "aarch64" -> "aarch64";
            case "x86", "i386", "i686" -> "x86";
            case "arm", "ppc64le", "s390x", "riscv64" -> arch.toLowerCase(Locale.ROOT);
            default -> "unknown";
        };
        return new EnvironmentSnapshot(os, architecture, shell(env.apply(windows ? "ComSpec" : "SHELL")),
                shell(parent), tools(env.apply("PATH"), windows));
    }

    private static String shell(String command) {
        if (command == null) return "unknown";
        String path = command.replace('\\', '/');
        String name = path.substring(path.lastIndexOf('/') + 1).toLowerCase(Locale.ROOT);
        if (name.endsWith(".exe")) name = name.substring(0, name.length() - 4);
        return SHELLS.contains(name) ? name : "unknown";
    }

    private static Map<String, Boolean> tools(String path, boolean windows) {
        Map<String, Boolean> found = new HashMap<>();
        TOOLS.forEach(tool -> found.put(tool, false));
        if (path == null) return found;
        List<String> extensions = windows ? List.of(".exe", ".cmd", ".bat", ".com") : List.of("");
        String[] entries = path.split(windows ? ";" : ":", 65);
        for (int i = 0; i < Math.min(64, entries.length); i++) {
            try {
                Path directory = Path.of(entries[i]);
                if (!directory.isAbsolute() || entries[i].startsWith("\\\\")) continue;
                for (String tool : TOOLS) {
                    if (found.get(tool)) continue;
                    for (String extension : extensions) {
                        Path file = directory.resolve(tool + extension);
                        if (Files.isRegularFile(file) && (windows || Files.isExecutable(file))) {
                            found.put(tool, true);
                            break;
                        }
                    }
                }
            } catch (InvalidPathException | SecurityException ignored) {
                // Skip unusable entries without disclosing their paths.
            }
        }
        return found;
    }
}

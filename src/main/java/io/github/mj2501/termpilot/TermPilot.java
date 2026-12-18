package io.github.mj2501.termpilot;

import io.github.mj2501.termpilot.cli.ContextCommand;
import io.github.mj2501.termpilot.context.EnvironmentSnapshot;
import io.github.mj2501.termpilot.platform.PlatformDetector;
import java.util.function.Supplier;
import picocli.CommandLine;
import picocli.CommandLine.Command;

@Command(name = "termpilot", mixinStandardHelpOptions = true, version = "TermPilot 0.1.0",
        description = "Inspect your local terminal environment.")
public final class TermPilot {
    public static void main(String[] args) {
        System.exit(cli(new PlatformDetector()::current).execute(args));
    }

    static CommandLine cli(Supplier<EnvironmentSnapshot> snapshot) {
        return new CommandLine(new TermPilot())
                .addSubcommand(new ContextCommand(snapshot))
                .setExpandAtFiles(false)
                .setParameterExceptionHandler((error, args) -> {
                    error.getCommandLine().getErr().println("Invalid arguments. Try termpilot --help.");
                    return CommandLine.ExitCode.USAGE;
                });
    }
}

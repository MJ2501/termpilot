package io.github.mj2501.termpilot.cli;

import com.google.gson.Gson;
import io.github.mj2501.termpilot.context.EnvironmentSnapshot;
import java.util.function.Supplier;
import picocli.CommandLine.Command;
import picocli.CommandLine.Model.CommandSpec;
import picocli.CommandLine.Option;
import picocli.CommandLine.Spec;

@Command(name = "context", description = "Show platform, shell and tool availability.")
public final class ContextCommand implements Runnable {
    private final Supplier<EnvironmentSnapshot> snapshot;

    @Spec CommandSpec spec;
    @Option(names = {"-h", "--help"}, usageHelp = true, description = "Show this help.")
    boolean help;
    @Option(names = "--json", description = "Print the snapshot as JSON.")
    boolean json;

    public ContextCommand(Supplier<EnvironmentSnapshot> snapshot) {
        this.snapshot = snapshot;
    }

    @Override
    public void run() {
        var context = snapshot.get();
        var out = spec.commandLine().getOut();
        if (json) {
            out.println(new Gson().toJson(context));
            return;
        }
        out.printf("OS: %s%nArchitecture: %s%nConfigured shell: %s%nInvoking shell: %s%nTools:%n",
                context.os(), context.architecture(), context.configuredShell(), context.invokingShell());
        context.tools().forEach((tool, found) ->
                out.printf("  %s: %s%n", tool, found ? "available" : "not found"));
    }
}

package io.github.mj2501.termpilot.context;

import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

public record EnvironmentSnapshot(String os, String architecture, String configuredShell,
                                  String invokingShell, Map<String, Boolean> tools) {
    public EnvironmentSnapshot {
        tools = Collections.unmodifiableMap(new TreeMap<>(tools));
    }
}

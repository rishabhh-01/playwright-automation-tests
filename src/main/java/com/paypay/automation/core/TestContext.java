package com.paypay.automation.core;

import java.util.HashMap;
import java.util.Map;

/**
 * Shared context for passing data between Cucumber steps.
 * Thread-safe for parallel execution.
 */
public class TestContext {
    private final ThreadLocal<Map<String, Object>> scenarioContext = ThreadLocal.withInitial(HashMap::new);

    /**
     * Store a value in the scenario context
     */
    public void set(String key, Object value) {
        scenarioContext.get().put(key, value);
    }

    /**
     * Get a value from the scenario context
     */
    @SuppressWarnings("unchecked")
    public <T> T get(String key) {
        return (T) scenarioContext.get().get(key);
    }

    /**
     * Get a value with a default if not found
     */
    @SuppressWarnings("unchecked")
    public <T> T getOrDefault(String key, T defaultValue) {
        return (T) scenarioContext.get().getOrDefault(key, defaultValue);
    }

    /**
     * Check if a key exists
     */
    public boolean contains(String key) {
        return scenarioContext.get().containsKey(key);
    }

    /**
     * Clear the scenario context
     */
    public void clear() {
        scenarioContext.get().clear();
    }

    /**
     * Remove the thread local
     */
    public void remove() {
        scenarioContext.remove();
    }
}

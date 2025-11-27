package me.tr.express.registries;

import java.util.HashMap;
import java.util.Map;

public class TrRegistry<T> {
    public static TrRegistry<?> instance;
    private final Map<String, T> registry = new HashMap<>();

    protected TrRegistry() {

    }

    public static TrRegistry<?> getInstance() {
        if (instance == null) {
            instance = new TrRegistry<>();
        }
        return instance;
    }

    public void register(String key, T value) {
        registry.put(key, value);
    }

    public void unregister(String key) {
        registry.remove(key);
    }

    public T get(String key) {
        return registry.get(key);
    }

    protected  Map<String, T> getRegistry() {
        return registry;
    }
}

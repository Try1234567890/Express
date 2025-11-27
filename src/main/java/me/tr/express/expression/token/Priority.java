package me.tr.express.expression.token;

public enum Priority {

    LOWEST,
    LOW,
    MEDIUM,
    HIGH,
    HIGHEST;

    private final byte number;

    Priority() {
        this.number = (byte) ordinal();
    }

    public byte asNumber() {
        return number;
    }

}

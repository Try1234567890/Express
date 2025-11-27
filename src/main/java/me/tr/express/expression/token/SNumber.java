package me.tr.express.expression.token;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SNumber implements Token {
    private final double number;

    public SNumber(double number) {
        this.number = number;
    }

    public double getNumber() {
        return number;
    }

    @NotNull
    @Override
    public String getSymbol() {
        return String.valueOf(number);
    }

    @Nullable
    @Override
    public String[] getAliases() {
        return new String[0];
    }

    @Override
    public String toString() {
        return getSymbol();
    }

    @Override
    public @NotNull Priority getPriority() {
        return Priority.LOWEST;
    }
}

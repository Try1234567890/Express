package me.tr.express.expression.token;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SEquals implements Token {
    @NotNull
    @Override
    public String getSymbol() {
        return "=";
    }

    @Nullable
    @Override
    public String[] getAliases() {
        return new String[]{"==", ";equal;"};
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

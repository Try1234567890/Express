package me.tr.express.expression.token.brackets;

import me.tr.express.expression.token.Priority;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SSquareOpen implements SOpenBracket {
    @NotNull
    @Override
    public String getSymbol() {
        return "[";
    }

    @Nullable
    @Override
    public String[] getAliases() {
        return new String[]{";square_open;", ";so;"};
    }

    @Override
    public String toString() {
        return getSymbol();
    }

    @Override
    public @NotNull Priority getPriority() {
        return Priority.MEDIUM;
    }
}

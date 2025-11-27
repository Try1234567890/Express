package me.tr.express.expression.token.brackets;

import me.tr.express.expression.token.Priority;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SRoundClose implements SCloseBracket {
    @NotNull
    @Override
    public String getSymbol() {
        return ")";
    }

    @Nullable
    @Override
    public String[] getAliases() {
        return new String[]{";round_close;", ";rc;"};
    }

    @Override
    public String toString() {
        return getSymbol();
    }

    @Override
    public @NotNull Priority getPriority() {
        return Priority.LOW;
    }
}

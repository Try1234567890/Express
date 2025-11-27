package me.tr.express.expression.token;

import me.tr.express.expression.operations.Addition;
import me.tr.express.expression.operations.Operation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SAddition implements SOperation {
    @NotNull
    @Override
    public String getSymbol() {
        return "+";
    }

    @Nullable
    @Override
    public String[] getAliases() {
        return new String[]{";addition;", ";add;"};
    }

    @Override
    public String toString() {
        return getSymbol();
    }

    @Override
    public @NotNull Priority getPriority() {
        return Priority.MEDIUM;
    }

    @Override
    public Operation asOperation(SNumber left, SNumber right) {
        return new Addition(left.getNumber(), right.getNumber());
    }
}

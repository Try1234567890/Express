package me.tr.express.expression.token;

import me.tr.express.expression.operations.Division;
import me.tr.express.expression.operations.Operation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SDivision implements SOperation {
    @NotNull
    @Override
    public String getSymbol() {
        return "/";
    }

    @Nullable
    @Override
    public String[] getAliases() {
        return new String[]{"÷", ";division;", ";divide;", ";div;"};
    }

    @Override
    public String toString() {
        return getSymbol();
    }

    @Override
    public @NotNull Priority getPriority() {
        return Priority.HIGH;
    }

    @Override
    public Operation asOperation(SNumber left, SNumber right) {
        return new Division(left.getNumber(), right.getNumber());
    }
}

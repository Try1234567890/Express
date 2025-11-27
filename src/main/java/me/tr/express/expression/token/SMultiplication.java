package me.tr.express.expression.token;

import me.tr.express.expression.operations.Multiplication;
import me.tr.express.expression.operations.Operation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SMultiplication implements SOperation {
    @NotNull
    @Override
    public String getSymbol() {
        return "*";
    }

    @Nullable
    @Override
    public String[] getAliases() {
        return new String[]{"·", ";multiplication;", ";multiply;", ";mul;", ";times;"};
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
        return new Multiplication(left.getNumber(), right.getNumber());
    }
}

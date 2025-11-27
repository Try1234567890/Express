package me.tr.express.expression.token;

import me.tr.express.expression.operations.Operation;
import me.tr.express.expression.operations.Square;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SSquare implements SOperation {
    @NotNull
    @Override
    public String getSymbol() {
        return "!^";
    }

    @Nullable
    @Override
    public String[] getAliases() {
        return new String[]{"√", ";square;", ";sq;"};
    }

    @Override
    public String toString() {
        return getSymbol();
    }

    @Override
    public @NotNull Priority getPriority() {
        return Priority.LOW;
    }

    public Operation asOperation(SNumber left) {
        return new Square(left.getNumber());
    }

    @Override
    public Operation asOperation(SNumber left, @Nullable SNumber right) {
        return new Square(left.getNumber());
    }
}

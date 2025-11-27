package me.tr.express.expression.token;

import me.tr.express.expression.operations.Operation;
import me.tr.express.expression.operations.Power;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SPower implements SOperation {
    @NotNull
    @Override
    public String getSymbol() {
        return "^";
    }

    @Nullable
    @Override
    public String[] getAliases() {
        return new String[]{"**", ";power;", ";pow;"};
    }

    @Override
    public String toString() {
        return getSymbol();
    }

    @Override
    public @NotNull Priority getPriority() {
        return Priority.HIGHEST;
    }

    @Override
    public Operation asOperation(SNumber left, SNumber right) {
        return new Power(left.getNumber(), right.getNumber());
    }
}

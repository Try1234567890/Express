package me.tr.express.expression.token;

import me.tr.express.registries.TrTermsRegistry;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Token {

    @NotNull String getSymbol();

    @Nullable String[] getAliases();

    @NotNull Priority getPriority();

    static TrTermsRegistry registry() {
        return TrTermsRegistry.getInstance();
    }
}

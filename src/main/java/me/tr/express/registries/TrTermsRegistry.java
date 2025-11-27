package me.tr.express.registries;

import me.tr.express.expression.token.*;
import me.tr.express.expression.token.brackets.*;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;

public class TrTermsRegistry extends TrRegistry<Token> {
    public static TrTermsRegistry instance;

    protected TrTermsRegistry() {

    }

    public static TrTermsRegistry getInstance() {
        if (instance == null) {
            instance = new TrTermsRegistry();
            Arrays.stream(new Token[]{
                    new SAddition(),
                    new SDivision(),
                    new SEquals(),
                    new SModule(),
                    new SMultiplication(),
                    new SPower(),
                    new SSquare(),
                    new SSubtraction(),
                    new SCurlyClose(),
                    new SCurlyOpen(),
                    new SRoundClose(),
                    new SRoundOpen(),
                    new SSquareClose(),
                    new SSquareOpen()
            }).forEach(term -> instance.register(term.getSymbol(), term));
        }
        return instance;
    }


    @Override
    public @Nullable Token get(String key) {
        Token term = super.get(key);
        if (term != null) {
            return term;
        }

        return getRegistry().entrySet().stream()
                .filter(entry ->
                        entry.getKey().equals(key) || entry.getValue().getSymbol().equals(key) ||
                                (entry.getValue().getAliases() != null && Arrays.asList(entry.getValue().getAliases()).contains(key)))
                .map(java.util.Map.Entry::getValue)
                .findFirst()
                .orElse(null);
    }
}

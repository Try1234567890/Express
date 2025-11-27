package me.tr.express.tokenizer;

public class TokenizerOptions {
    private final Tokenizer parser;

    public TokenizerOptions(Tokenizer parser) {
        this.parser = parser;
    }

    public Tokenizer getParser() {
        return parser;
    }
}

package me.tr.express.tokenizer;

import me.tr.express.expression.token.Token;

import java.util.List;

public interface Tokenizer {

    List<Token> tokenize(String str);

    TokenizerOptions getOptions();
}

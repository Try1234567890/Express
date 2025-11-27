package me.tr.express.expression;

import me.tr.express.expression.token.Token;

import java.util.List;

public interface Expression {

    List<Token> getTerms();

    String asString();

    String resolve();

}

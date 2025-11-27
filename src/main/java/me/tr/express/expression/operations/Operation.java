package me.tr.express.expression.operations;

import me.tr.express.expression.token.Token;

public interface Operation {

    String asString();

    Token getSymbol();

    Operation getRight();

    Operation getLeft();

    double evaluate();
}

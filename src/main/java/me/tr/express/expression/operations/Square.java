package me.tr.express.expression.operations;

import me.tr.express.expression.token.Token;

public class Square implements Operation {
    private final Operation value;

    public Square(Operation left) {
        this.value = left;
    }

    public Square(double value) {
        this.value = new Constant(value);
    }

    @Override
    public String asString() {
        return "√" + getLeft().asString();
    }

    @Override
    public Token getSymbol() {
        return Token.registry().get("√");
    }

    @Override
    public Operation getRight() {
        return value;
    }

    @Override
    public Operation getLeft() {
        return value;
    }

    @Override
    public double evaluate() {
        return Math.sqrt(getLeft().evaluate());
    }
}

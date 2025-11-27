package me.tr.express.expression.operations;

import me.tr.express.expression.token.Token;

public class Multiplication implements Operation {
    private final Operation left;
    private final Operation right;

    public Multiplication(Operation left, Operation right) {
        this.left = left;
        this.right = right;
    }

    public Multiplication(double left, double right) {
        this.left = new Constant(left);
        this.right = new Constant(right);
    }

    @Override
    public String asString() {
        return getLeft().asString() + "*" + getRight().asString();
    }

    @Override
    public Token getSymbol() {
        return Token.registry().get("*");
    }

    @Override
    public Operation getRight() {
        return right;
    }

    @Override
    public Operation getLeft() {
        return left;
    }

    @Override
    public double evaluate() {
        return getLeft().evaluate() * getRight().evaluate();
    }
}

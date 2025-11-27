package me.tr.express.expression.operations;

import me.tr.express.expression.token.SNumber;
import me.tr.express.expression.token.Token;

public class Constant implements Operation {
    private final double value;

    public Constant(double value) {
        this.value = value;
    }

    @Override
    public String asString() {
        return String.valueOf(value);
    }

    @Override
    public Token getSymbol() {
        return new SNumber(value);
    }

    @Override
    public Operation getRight() {
        return this;
    }

    @Override
    public Operation getLeft() {
        return this;
    }

    @Override
    public double evaluate() {
        return value;
    }
}

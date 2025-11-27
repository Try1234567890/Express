package me.tr.express.ast;

import me.tr.express.expression.operations.Operation;

public class Node {
    private final Operation operation;
    private final Node left;
    private final Node right;

    public Node(Operation operation, Node left, Node right) {
        this.operation = operation;
        this.left = left;
        this.right = right;
    }

    public Operation getOperation() {
        return operation;
    }

    public Node getLeft() {
        return left;
    }

    public Node getRight() {
        return right;
    }
}

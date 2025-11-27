package me.tr.express.expression.token;

import me.tr.express.expression.operations.Operation;

public interface SOperation extends Token {

    Operation asOperation(SNumber left, SNumber right);

}

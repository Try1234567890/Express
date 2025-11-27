package me.tr.express.parser;

import me.tr.express.ast.AST;
import me.tr.express.expression.token.Token;

import java.util.List;

public interface Parser {

    AST parse(List<Token> tokens);

    ParserOptions getOptions();

}

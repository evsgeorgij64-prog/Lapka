package evsik.lapka.parser;

import evsik.lapka.lexer.token.Token;
import evsik.lapka.lexer.token.TokenType;
import evsik.lapka.lib.Variables;
import evsik.lapka.lib.values.*;
import evsik.lapka.parser.ast.FunctionDefineStatement;
import evsik.lapka.parser.ast.expressions.*;
import evsik.lapka.parser.ast.statements.*;

import java.util.ArrayList;
import java.util.List;

public class Parser {
    public static final Token EOF = new Token(TokenType.EOF, "");

    private final int size;
    private final List<Token> tokens;
    private int pos;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
        size = tokens.size();
        pos = 0;
    }

    public List<Statement> parse() {
        final List<Statement> result = new ArrayList<>();

        while (!match(TokenType.EOF)) {
            result.add(statement());
        }

        return result;
    }

    private BlockStatement parseBlock() {
        final List<Statement> result = new ArrayList<>();

        if (match(TokenType.LBRACE)) {
            while (!match(TokenType.RBRACE) && !match(TokenType.EOF)) {
                result.add(statement());
            }

            if (get(-1).getType() != TokenType.RBRACE) error("Ожидалось закрытие блока");
        }
        else result.add(statement());

        return new BlockStatement(result);
    }

    private Statement statement() {
        if (match(TokenType.IF)) {
            return ifElse();
        }
        if (match(TokenType.WHILE)) {
            return whileStatement();
        }
        if (match(TokenType.REPEAT)) {
            return repeatStatement();
        }
        if (match(TokenType.BREAK)) {
            return new BreakStatement();
        }
        if (match(TokenType.CONTINUE)) {
            return new ContinueStatement();
        }
        if (match(TokenType.RETURN)) {
            return new ReturnStatement(expression());
        }
        if (match(TokenType.DEF)) {
            return functionDefine();
        }
        if (get(0).getType() == TokenType.WORD && get(1).getType() == TokenType.LPAREN) {
            final String name = get(0).getValue();
            pos++;
            consume(TokenType.LPAREN);
            return new ExpressionStatement(function(name));
        }
        return assignmentStatement();
    }

    private Statement assignmentStatement() {
        if (match(TokenType.LET)) {
            final Token word = consume(TokenType.WORD);
            consume(TokenType.EQ);

            final String name = word.getValue();

            return new AssignmentStatement(name, expression(), true);
        }
        if ((match(TokenType.WORD))) {
            final Token word = get(-1);
            if (match(TokenType.EQ)) {
                final String name = word.getValue();

                return new AssignmentStatement(name, expression(), false);
            }
            if (match(TokenType.LBRACKET)) {
                final Expression index = expression();

                consume(TokenType.RBRACKET);
                consume(TokenType.EQ);

                return new ArrayAssignmentStatement(word.getValue(), index, expression());
            }
        }
        error("Неизвестная инструкция '" + get(0) + "'");
        return null;
    }

    private FunctionDefineStatement functionDefine() {
        final String name = consume(TokenType.WORD).getValue();

        final List<String> argNames = new ArrayList<>();

        consume(TokenType.LPAREN);

        while (!match(TokenType.EOF)) {
            if (match(TokenType.RPAREN)) break;
            argNames.add(consume(TokenType.WORD).getValue());
            if (match(TokenType.RPAREN)) break;
            consume(TokenType.COMMA);
        }

        if (!(get(-1).getType() == TokenType.RPAREN)) error("Ожидалось закрытие блока аргументов");

        final BlockStatement body = parseBlock();

        return new FunctionDefineStatement(name, argNames, body);
    }

    private Statement repeatStatement() {
        final double from;
        final double to;
        if (match(TokenType.FROM)) {
            if (match(TokenType.WORD)) from = Variables.get(get(-1).getValue()).asDouble();
            else if (match(TokenType.NUMBER)) from = new StringValue(get(-1).getValue()).asDouble();
            else {
                error("Ожидалось числовое значение \"от\"");
                return null;
            }

            consume(TokenType.TO);
        }
        else {
            from = 1;
        }

        if (match(TokenType.WORD)) to = Variables.get(get(-1).getValue()).asDouble();
        else if (match(TokenType.NUMBER)) to = new StringValue(get(-1).getValue()).asDouble();
        else {
            error("Ожидалось числовое значение \"до\"");
            return null;
        }

        final BlockStatement body = parseBlock();

        return new RepeatStatement(from, to, body);
    }

    private Statement whileStatement() {
        final Expression condition = expression();
        final BlockStatement body = parseBlock();

        return new WhileStatement(condition, body);
    }

    private Statement ifElse() {
        final Expression condition = expression();
        final BlockStatement ifStatement = parseBlock();
        final BlockStatement elseStatement;
        if (match(TokenType.ELSE)) {
            elseStatement = parseBlock();
        }
        else {
            elseStatement = null;
        }
        return new IfStatement(condition, ifStatement, elseStatement);
    }

    private Expression function(String name) {
        final FunctionalExpression function = new FunctionalExpression(name);

        while (!match(TokenType.EOF)) {
            if (match(TokenType.RPAREN)) break;
            function.addArgument(expression());
            if (match(TokenType.RPAREN)) break;
            consume(TokenType.COMMA);
        }

        return function;
    }

    private Expression expression() {
        return logicalOr();
    }

    private Expression logicalOr() {
        Expression result = logicalAnd();

        while (true) {
            if (match(TokenType.OR)) {
                result = new ConditionExpression("||", result, logicalAnd());
                continue;
            }
            break;
        }

        return result;
    }

    private Expression logicalAnd() {
        Expression result = equality();

        while (true) {
            if (match(TokenType.AND)) {
                result = new ConditionExpression("&&", result, equality());
                continue;
            }
            break;
        }

        return result;
    }

    private Expression equality() {
        Expression result = conditional();

        if (match(TokenType.EQEQ)) {
            return new ConditionExpression("==", result, conditional());
        }
        if (match(TokenType.NEQ)) {
            return new ConditionExpression("!=", result, conditional());
        }

        return result;
    }

    private Expression conditional() {
        Expression result = additive();

        while (true) {
            if (match(TokenType.LT)) {
                result = new ConditionExpression("<", result, additive());
                continue;
            }
            if (match(TokenType.GT)) {
                result = new ConditionExpression(">", result, additive());
                continue;
            }
            if (match(TokenType.LE)) {
                result = new ConditionExpression("<=", result, additive());
                continue;
            }
            if (match(TokenType.GE)) {
                result = new ConditionExpression(">=", result, additive());
                continue;
            }
            if (match(TokenType.NOT)) {
                result = new ConditionExpression("!", result, additive());
                continue;
            }
            break;
        }

        return result;
    }

    private Expression additive() {
        Expression result = multiplicative();

        while (true) {
            if (match(TokenType.PLUS)) {
                result = new BinaryExpression('+', result, multiplicative());
                continue;
            }
            if (match(TokenType.MINUS)) {
                result = new BinaryExpression('-', result, multiplicative());
                continue;
            }
            break;
        }

        return result;
    }

    private Expression multiplicative() {
        Expression result = power();

        while (true) {
            if (match(TokenType.STAR)) {
                result = new BinaryExpression('*', result, power());
                continue;
            }
            if (match(TokenType.SLASH)) {
                result = new BinaryExpression('/', result, power());
                continue;
            }
            if (match(TokenType.PERCENT)) {
                result = new BinaryExpression('%', result, power());
                continue;
            }
            break;
        }

        return result;
    }

    private Expression power() {
        Expression result = unary();

        while (true) {
            if (match(TokenType.CARET)) {
                result = new BinaryExpression('^', result, unary());
                continue;
            }
            break;
        }

        return result;
    }

    private Expression unary() {
        if (match(TokenType.MINUS)) {
            return new UnaryExpression('-', primary());
        }
        if (match(TokenType.PLUS)) {
            return new UnaryExpression('+', primary());
        }
        return primary();
    }

    private Expression primary() {
        final Token current = get(0);
        if (match(TokenType.NUMBER)) {
            return new ValueExpression(Double.parseDouble(current.getValue()));
        }
        if (match(TokenType.LPAREN)) {
            Expression result = expression();
            match(TokenType.RPAREN);
            return result;
        }
        if (match(TokenType.WORD)) {
            if (match(TokenType.LPAREN)) {
                return function(current.getValue());
            }
            if (match(TokenType.LBRACKET)) {
                Expression index = expression();
                consume(TokenType.RBRACKET);
                return new ArrayAccessExpression(current.getValue(), index);
            }
            return new VariableExpression(current.getValue());
        }
        if (match(TokenType.STRING)) {
            return new ValueExpression(current.getValue());
        }
        if (match(TokenType.TRUE)) {
            return new ValueExpression(true);
        }
        if (match(TokenType.FALSE)) {
            return new ValueExpression(false);
        }

        pos++;
        error("Неизвестное выражение '" + current + "'");
        return null;
    }

    private Token consume(TokenType type) {
        final Token current = get(0);
        pos++;
        if (current.getType() != type) error("Ожидался токен '" + type + "'");
        return current;
    }

    private boolean match(TokenType type) {
        final Token current = get(0);
        if (current.getType() != type) return false;
        pos++;
        return true;
    }

    private Token get(int add) {
        final int position = pos + add;

        if (position >= size) return EOF;
        return tokens.get(position);
    }

    private void error(String message) {
        throw new RuntimeException("Ошибка Лапки (~" + pos + "-е слово по всему файлу): " + message);
    }
}
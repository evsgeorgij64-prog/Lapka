package evsik.lapka.lexer;

import evsik.lapka.lexer.token.Token;
import evsik.lapka.lexer.token.TokenType;

import java.util.ArrayList;
import java.util.List;

public class Lexer {
    private List<Token> tokens;
    private int pos;
    private int line;
    private int posAtThisLine;
    private final int length;
    private final String input;

    public Lexer(String input) {
        tokens = new ArrayList<>();
        this.input = input;
        length = input.length();
        pos = 0;
        line = 1;
        posAtThisLine = pos + 1;
    }

    public List<Token> tokenize() {
        while (pos < length) {
            final char current = peek(0);

            if (Character.isDigit(current)) tokenizeNumber();
            else if (Character.isLetter(current) || current == '_') tokenizeWord();
            else if (current == '#') {
                next();
                tokenizeComment();
            }
            else if (current == '"') tokenizeString();
            else tokenizeOperator();
        }
        return tokens;
    }

    private void tokenizeComment() {
        char commentChar = peek(0);

        if (commentChar != '*') {
            while (commentChar != '\n' && commentChar != '\0') {
                commentChar = next();
            }
        }
        else {
            while (commentChar != '\0') {
                if (commentChar == '*') {
                    commentChar = next();
                    if (commentChar == '#') {
                        break;
                    }
                }
                commentChar = next();
            }
            if (commentChar != '#') error("Ожидалось закрытие многострочного комментария");
        }
        next();
    }

    private void tokenizeOperator() {
        char current = peek(0);
        char nextCh = peek(1);

        if (current == '=' && nextCh == '=') { next(); next(); addToken(TokenType.EQEQ); return; }
        if (current == '!' && nextCh == '=') { next(); next(); addToken(TokenType.NEQ); return; }
        if (current == '<' && nextCh == '=') { next(); next(); addToken(TokenType.LE); return; }
        if (current == '>' && nextCh == '=') { next(); next(); addToken(TokenType.GE); return; }

        switch (current) {
            case '+' -> addToken(TokenType.PLUS);
            case '-' -> addToken(TokenType.MINUS);
            case '*' -> addToken(TokenType.STAR);
            case '/' -> addToken(TokenType.SLASH);
            case '%' -> addToken(TokenType.PERCENT);
            case '^' -> addToken(TokenType.CARET);
            case '(' -> addToken(TokenType.LPAREN);
            case ')' -> addToken(TokenType.RPAREN);
            case '{' -> addToken(TokenType.LBRACE);
            case '}' -> addToken(TokenType.RBRACE);
            case '[' -> addToken(TokenType.LBRACKET);
            case ']' -> addToken(TokenType.RBRACKET);
            case '=' -> addToken(TokenType.EQ);
            case '<' -> addToken(TokenType.LT);
            case '>' -> addToken(TokenType.GT);
            case ',' -> addToken(TokenType.COMMA);
        }
        next();
    }

    private void tokenizeString() {
        StringBuilder buffer = new StringBuilder();
        char current = next();
        while (current != '"' && current != '\0') {
            if (current == '\\') {
                current = next();
                if (current == 'n') {
                    current = next();
                    buffer.append('\n');
                    continue;
                }
                if (current == 't') {
                    current = next();
                    buffer.append('\t');
                    continue;
                }
                if (current == '\\') {
                    current = next();
                    buffer.append('\\');
                    continue;
                }
                if (current == '"') {
                    current = next();
                    buffer.append('"');
                    continue;
                }
            }
            buffer.append(current);
            current = next();
        }

        if (current != '"') error("Ожидалась закрывающая кавычка");
        next();

        addToken(TokenType.STRING, buffer.toString());
    }

    private void tokenizeWord() {
        final StringBuilder buffer = new StringBuilder();
        char current = peek(0);

        while (Character.isLetterOrDigit(current) || current == '_') {
            buffer.append(current);
            current = next();
        }
        final String value = buffer.toString();
        switch (value) {
            case "пусть" -> addToken(TokenType.LET);
            case "если" -> addToken(TokenType.IF);
            case "иначе" -> addToken(TokenType.ELSE);
            case "не" -> addToken(TokenType.NOT);
            case "и" -> addToken(TokenType.AND);
            case "или" -> addToken(TokenType.OR);
            case "пока" -> addToken(TokenType.WHILE);
            case "повторять" -> addToken(TokenType.REPEAT);
            case "от" -> addToken(TokenType.FROM);
            case "до" -> addToken(TokenType.TO);
            case "прервать" -> addToken(TokenType.BREAK);
            case "дальше" -> addToken(TokenType.CONTINUE);
            case "истина" -> addToken(TokenType.TRUE);
            case "ложь" -> addToken(TokenType.FALSE);
            case "лапа" -> addToken(TokenType.DEF);
            case "вернуть" -> addToken(TokenType.RETURN);
            default -> addToken(TokenType.WORD, value);
        }
    }

    private void tokenizeNumber() {
        final StringBuilder buffer = new StringBuilder();
        char current = peek(0);

        while (Character.isDigit(current) || current == '.') {
            if (current == '.') {
                if (buffer.indexOf(".") != -1) error("Две точки в числе");
            }
            buffer.append(current);
            current = next();
        }
        addToken(TokenType.NUMBER, buffer.toString());
    }

    private char next() {
        pos++;
        posAtThisLine++;

        final char current = peek(0);

        if (current == '\n') {
            line++;
        }
        if (peek(-1) == '\n') {
            posAtThisLine = 1;
        }

        return current;
    }

    private char peek(int add) {
        final int position = pos + add;

        if (position >= length)
            return '\0';

        return input.charAt(position);
    }

    private void addToken(TokenType type) {
        tokens.add(new Token(type, ""));
    }

    private void addToken(TokenType type, String name) {
        tokens.add(new Token(type, name));
    }

    private void error(String message) {
        throw new RuntimeException("Ошибка Лапки (" + line + ":" + posAtThisLine + "): " + message);
    }
}
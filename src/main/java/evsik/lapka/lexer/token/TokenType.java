package evsik.lapka.lexer.token;

public enum TokenType {
    NUMBER,
    STRING,

    PLUS,
    MINUS,
    STAR,
    SLASH,
    PERCENT,
    CARET,
    EQ,
    EQEQ,
    NEQ,
    LT,
    GT,
    LE,
    GE,

    // keywords
    LET,
    IF,
    ELSE,
    NOT,
    AND,
    OR,
    WHILE,
    REPEAT,
    FROM,
    TO,
    BREAK,
    CONTINUE,
    TRUE,
    FALSE,
    DEF,
    RETURN,

    LPAREN,
    RPAREN,
    LBRACE,
    RBRACE,
    LBRACKET,
    RBRACKET,
    AMP,
    BAR,
    COMMA,

    WORD,

    EOF,
}
package evsik.lapka.lexer.token;

public class Token {
    private TokenType type;
    private String value;

    public Token() {}

    public Token(TokenType type, String value) {
        this.type = type;
        this.value = value;
    }

    public void setType(TokenType type) {
        this.type = type;
    }

    public void setValue(String name) {
        this.value = value;
    }

    public TokenType getType() {
        return type;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return type + " " + value;
    }
}

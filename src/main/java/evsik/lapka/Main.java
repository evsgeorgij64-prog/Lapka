package evsik.lapka;

import evsik.lapka.lexer.Lexer;
import evsik.lapka.lexer.token.Token;
import evsik.lapka.parser.Parser;
import evsik.lapka.parser.ast.statements.Statement;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0)
            System.out.println("Используй \"lapka file.lap\"");
        else if (args.length == 1) {
            final String input;
            try {
                input = Files.readString(Path.of(args[0]));
            }
            catch (IOException e) {
                System.out.println("Не найден файл \"" + args[0] + "\"");
                return;
            }

            final List<Token> tokens = new Lexer(input).tokenize();
            final List<Statement> statements = new Parser(tokens).parse();

            for (Statement stmt : statements) {
                stmt.execute();
            }
        }
        else
            System.out.println("Используй \"lapka file.lap\"");
    }
}
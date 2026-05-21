import java.util.ArrayList;
import java.util.List;

public class Lexer {
    public List<Token> tokenize(String markdownText) {
        List<Token> tokens = new ArrayList<>();

        String[] lines = markdownText.split("\\R", -1);

        for (String line : lines) {
            String stripped = line.trim();

            if (stripped.isEmpty()) {
                tokens.add(new Token(TokenType.BLANK_LINE, ""));
            } else if (stripped.startsWith("#")) {
                int level = countHeadingLevel(stripped);
                String text = stripped.substring(level).trim();

                if (level >= 1 && level <= 6 && !text.isEmpty()) {
                    tokens.add(new Token(TokenType.HEADING, text, level));
                } else {
                    tokens.add(new Token(TokenType.TEXT, stripped));
                }
            } else if (stripped.startsWith("- ")) {
                String itemText = stripped.substring(2).trim();
                tokens.add(new Token(TokenType.LIST_ITEM, itemText));
            } else {
                tokens.add(new Token(TokenType.TEXT, stripped));
            }
        }

        tokens.add(new Token(TokenType.EOF, ""));
        return tokens;
    }

    private int countHeadingLevel(String line) {
        int count = 0;

        while (count < line.length() && line.charAt(count) == '#') {
            count++;
        }

        return count;
    }
}

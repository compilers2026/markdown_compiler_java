import java.util.ArrayList;
import java.util.List;

public class Parser {
    private List<Token> tokens;
    private int position;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
        this.position = 0;
    }

    public DocumentNode parse() {
        List<Node> children = new ArrayList<>();

        while (currentToken().type != TokenType.EOF) {
            Token token = currentToken();

            if (token.type == TokenType.BLANK_LINE) {
                advance();
            } else if (token.type == TokenType.HEADING) {
                children.add(new HeadingNode(token.level, token.text));
                advance();
            } else if (token.type == TokenType.TEXT) {
                children.add(new ParagraphNode(token.text));
                advance();
            } else if (token.type == TokenType.LIST_ITEM) {
                children.add(parseUnorderedList());
            } else {
                throw new RuntimeException("Unexpected token: " + token);
            }
        }

        return new DocumentNode(children);
    }

    private UnorderedListNode parseUnorderedList() {
        List<String> items = new ArrayList<>();

        while (currentToken().type == TokenType.LIST_ITEM) {
            items.add(currentToken().text);
            advance();
        }

        return new UnorderedListNode(items);
    }

    private Token currentToken() {
        return tokens.get(position);
    }

    private void advance() {
        position++;
    }
}

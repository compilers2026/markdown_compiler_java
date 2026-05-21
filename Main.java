import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.out.println("Usage: java Main input.md output.html [--tokens] [--ast]");
            return;
        }

        String inputFile = args[0];
        String outputFile = args[1];

        boolean showTokens = hasFlag(args, "--tokens");
        boolean showAst = hasFlag(args, "--ast");

        String input = Files.readString(Paths.get(inputFile));

        Lexer lexer = new Lexer();
        List<Token> tokens = lexer.tokenize(input);

        if (showTokens) {
            System.out.println("TOKENS:");
            for (Token token : tokens) {
                System.out.println(token);
            }
            System.out.println();
        }

        Parser parser = new Parser(tokens);
        DocumentNode document = parser.parse();

        if (showAst) {
            System.out.println("AST:");
            printAst(document, 0);
            System.out.println();
        }

        HtmlGenerator generator = new HtmlGenerator();
        String html = generator.generate(document);

        Files.writeString(Paths.get(outputFile), html);

        System.out.println("Compiled " + inputFile + " to " + outputFile);
    }

    private static boolean hasFlag(String[] args, String flag) {
        for (String arg : args) {
            if (arg.equals(flag)) {
                return true;
            }
        }

        return false;
    }

    private static void printAst(Node node, int indent) {
        String spaces = " ".repeat(indent);

        if (node instanceof DocumentNode) {
            System.out.println(spaces + "DocumentNode");

            DocumentNode document = (DocumentNode) node;
            for (Node child : document.children) {
                printAst(child, indent + 2);
            }
        } else if (node instanceof HeadingNode) {
            HeadingNode heading = (HeadingNode) node;
            System.out.println(
                spaces + "HeadingNode(level=" + heading.level + ", text=" + heading.text + ")"
            );
        } else if (node instanceof ParagraphNode) {
            ParagraphNode paragraph = (ParagraphNode) node;
            System.out.println(
                spaces + "ParagraphNode(text=" + paragraph.text + ")"
            );
        } else if (node instanceof UnorderedListNode) {
            UnorderedListNode list = (UnorderedListNode) node;
            System.out.println(spaces + "UnorderedListNode");

            for (String item : list.items) {
                System.out.println(spaces + "  Item: " + item);
            }
        }
    }
}

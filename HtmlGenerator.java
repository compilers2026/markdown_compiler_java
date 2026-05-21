public class HtmlGenerator {
    public String generate(Node node) {
        if (node instanceof DocumentNode) {
            return generateDocument((DocumentNode) node);
        } else if (node instanceof HeadingNode) {
            return generateHeading((HeadingNode) node);
        } else if (node instanceof ParagraphNode) {
            return generateParagraph((ParagraphNode) node);
        } else if (node instanceof UnorderedListNode) {
            return generateUnorderedList((UnorderedListNode) node);
        }

        throw new RuntimeException("Unknown node type: " + node.getClass().getSimpleName());
    }

    private String generateDocument(DocumentNode document) {
        StringBuilder html = new StringBuilder();

        html.append("<!DOCTYPE html>\n");
        html.append("<html>\n");
        html.append("<head>\n");
        html.append("  <meta charset=\"UTF-8\">\n");
        html.append("  <title>Markdown Output</title>\n");
        html.append("</head>\n");
        html.append("<body>\n");

        for (Node child : document.children) {
            html.append(generate(child)).append("\n");
        }

        html.append("</body>\n");
        html.append("</html>\n");

        return html.toString();
    }

    private String generateHeading(HeadingNode heading) {
        String text = processInline(heading.text);
        return "<h" + heading.level + ">" + text + "</h" + heading.level + ">";
    }

    private String generateParagraph(ParagraphNode paragraph) {
        String text = processInline(paragraph.text);
        return "<p>" + text + "</p>";
    }

    private String generateUnorderedList(UnorderedListNode list) {
        StringBuilder html = new StringBuilder();

        html.append("<ul>\n");

        for (String item : list.items) {
            html.append("  <li>").append(processInline(item)).append("</li>\n");
        }

        html.append("</ul>");

        return html.toString();
    }

    private String processInline(String text) {
        text = escapeHtml(text);

        text = text.replaceAll("\\*\\*(.+?)\\*\\*", "<strong>$1</strong>");
        text = text.replaceAll("\\*(.+?)\\*", "<em>$1</em>");
        text = text.replaceAll("`(.+?)`", "<code>$1</code>");

        return text;
    }

    private String escapeHtml(String text) {
        return text
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;");
    }
}

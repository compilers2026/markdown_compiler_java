import java.util.List;

abstract class Node {
}

class DocumentNode extends Node {
    public List<Node> children;

    public DocumentNode(List<Node> children) {
        this.children = children;
    }
}

class HeadingNode extends Node {
    public int level;
    public String text;

    public HeadingNode(int level, String text) {
        this.level = level;
        this.text = text;
    }
}

class ParagraphNode extends Node {
    public String text;

    public ParagraphNode(String text) {
        this.text = text;
    }
}

class UnorderedListNode extends Node {
    public List<String> items;

    public UnorderedListNode(List<String> items) {
        this.items = items;
    }
}

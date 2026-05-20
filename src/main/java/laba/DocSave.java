package laba;

public class DocSave {
    private final String title;
    private final String content;
    private final String author;
    private final String format;

    public DocSave(String title, String content,
                   String author, String format) {
        this.title = title;
        this.content = content;
        this.author = author;
        this.format = format;
    }

    public Document toDocument() {
        return new Doc(title, content, author, format);
    }
}
package laba;

public class Doc implements Document {
    private final String title;

    private final String content;

    private final String author;

    private final String format;

    public Doc(String title, String content, String author, String format) {
        this.title = title;
        this.content = content;
        this.author = author;
        this.format = format;
    }

    @Override
    public String toString() {
        return "Document{" +
                "title ='" + title + '\'' +
                ", content ='" + content + '\'' +
                ", author ='" + author + '\'' +
                ", format ='" + format + '\'' +
                '}';
    }

    @Override
    public DocSave save() {
        return new DocSave(title, content, author, format);
    }
}

package laba;

public class DocBuilder {
    private final String title;

    private final String content;

    private final String author;

    private final String format;

    public DocBuilder() {
        title = "no_title";
        content = "no_content";
        author = "no_author";
        format = "txt";
    }

    public DocBuilder(String title, String content, String author, String format) {
        this.title = title;
        this.content = content;
        this.author = author;
        this.format = format;
    }

    public DocBuilder setTitle(String title) {
        return new DocBuilder(title, this.content, this.author, this.format);
    }

    public DocBuilder setContent(String content) {
        return new DocBuilder(this.title, content, this.author, this.format);
    }

    public DocBuilder setAuthor(String author) {
        return new DocBuilder(this.title, this.content, author, this.format);
    }

    public DocBuilder setFormat(String format) {
        return new DocBuilder(this.title, this.content, this.author, format);
    }

    public Document build() {
        return new Doc(title, content, author, format);
    }
}

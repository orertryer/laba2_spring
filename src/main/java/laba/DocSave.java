package laba;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DocSave {
    private final String title;
    private final String content;
    private final String author;
    private final String format;
    private final String time;

    public DocSave(String title, String content,
                   String author, String format) {
        this.title = title;
        this.content = content;
        this.author = author;
        this.format = format;
        LocalDateTime now = LocalDateTime.now();
        this.time = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}
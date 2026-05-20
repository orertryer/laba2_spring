package laba;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class DocObserverLogger implements DocObserver {

    private void log(String event, String info) {
        LocalDateTime now = LocalDateTime.now();
        String time = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println("[" + time + "] " + event + ": " + info);
    }

    @Override
    public void documentAdded(Document document) {
        log("Document added", document.toString());
        System.out.println("Object class: " + document.getClass().getTypeName());
    }

    @Override
    public void documentRemoved(Document document) {
        log("Document deleted", document.toString());
        System.out.println("Object class: " + document.getClass().getTypeName());
    }

    @Override
    public void documentUpdated(Document old, Document updated) {
        log("Document changed", old.toString() + " -> " + updated.toString());
        System.out.println("Object class: " + updated.getClass().getTypeName());
    }

    @Override
    public void allDocumentsRemoved() {
        LocalDateTime now = LocalDateTime.now();
        String time = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println("[" + time + "] All documents have been deleted");
    }
}
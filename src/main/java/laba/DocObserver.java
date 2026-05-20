package laba;

public interface DocObserver {
    void documentAdded(Document document);

    void documentRemoved(Document document);

    void documentUpdated(Document old, Document updated);

    void allDocumentsRemoved();
}

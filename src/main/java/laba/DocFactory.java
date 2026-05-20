package laba;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class DocFactory {
    private final List<Document> links = new ArrayList<>();

    private final List<DocObserver> observers = new ArrayList<>();

    private final Map<Integer, List<DocSave>> saves = new HashMap<>();

    public void addDocument(Document doc) {
        DocSave docSaved = doc.save();
        links.add(doc);
        documentAdded(doc);

        int index = links.size() - 1;
        saveState(index);

    }

    public void remove(int number) {
        if (number >= 0 && number < links.size()) {
            Document removedDoc = links.get(number);
            links.remove(number);

            saves.remove(number);
            Map<Integer, List<DocSave>> newMementos = new HashMap<>();
            for (Map.Entry<Integer, List<DocSave>> entry : saves.entrySet()) {
                int newKey = entry.getKey() > number ? entry.getKey() - 1 : entry.getKey();
                newMementos.put(newKey, entry.getValue());
            }
            saves.clear();
            saves.putAll(newMementos);

            documentRemoved(removedDoc);
        }
    }

    public void printAllLinks() {
        if (!links.isEmpty()) {
            for (int i = 0; i < links.size(); i++) {
                System.out.println((i + 1) + ". " + links.get(i));
            }
        }
        else {
            System.out.println("!No links!");
        }
    }

    public void deleteAllLinks() {
        if (!links.isEmpty()) {
            links.clear();
            saves.clear();
            allDocumentsRemoved();
        }
    }

    private void allDocumentsRemoved() {
        for (DocObserver observer : observers) {
            observer.allDocumentsRemoved();
        }
    }

    public void update(int number, Document updated) {
        if (number >= 0 && number < links.size()) {
            saveState(number);
            Document old = links.get(number);
            links.set(number, updated);
            documentUpdated(old, updated);
        }
    }

    public int getSize() {
        return links.size();
    }

    public Document getDocument(int index) {
        if (index >= 0 && index < links.size()) {
            return links.get(index);
        }
        return null;
    }

    public void addObserver(DocObserver observer) {
        observers.add(observer);
    }

    private void documentAdded(Document document) {
        for (DocObserver observer : observers) {
            observer.documentAdded(document);
        }
    }

    private void documentRemoved(Document document) {
        for (DocObserver observer : observers) {
            observer.documentRemoved(document);
        }
    }

    private void documentUpdated(Document old, Document updated) {
        for (DocObserver observer : observers) {
            observer.documentUpdated(old , updated);
        }
    }

    private void saveState(int number) {
        if (number >= 0 && number < links.size()) {
            Document doc = links.get(number);

            DocSave save = doc.save();
            if (!saves.containsKey(number)) {
                saves.put(number, new ArrayList<>());
            }

            List<DocSave> docSaves = saves.get(number);
            docSaves.add(save);
        }
    }
}

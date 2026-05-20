package laba;

import org.springframework.beans.factory.annotation.Autowired;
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

    public void restoreFromSave(int index, DocSave save) {
        if (index >= 0 && index < links.size()) {
            Document restored = save.toDocument(); // нужно добавить метод toDocument()
            links.set(index, restored);
            documentUpdated(links.get(index), restored);
        }
    }


    public boolean undo(int index) {
        if (saves.containsKey(index) && saves.get(index).size() >= 2) {
            List<DocSave> docSaves = saves.get(index);
            docSaves.removeLast(); // удаляем текущее
            DocSave previous = docSaves.getLast();
            restoreFromSave(index, previous);
            return true;
        }
        return false;
    }

    @Autowired
    public void setObservers(List<DocObserver> observers) {
        this.observers.addAll(observers);
    }
}

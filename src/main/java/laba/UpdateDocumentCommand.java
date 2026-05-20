package laba;

public class UpdateDocumentCommand implements Command{
    private final DocFactory factory;

    private final int index;

    private final Document newDocument;

    public UpdateDocumentCommand(DocFactory factory, int index, Document newDocument) {
        this.factory = factory;
        this.index = index;
        this.newDocument = newDocument;
    }


    @Override
    public void execute() {
        if (index >= 0 && index < factory.getSize()) {
            Document oldDocument = factory.getDocument(index);
            factory.update(index, newDocument);
        }
    }
}

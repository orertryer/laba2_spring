package laba;

import org.springframework.stereotype.Component;

@Component
public class CommandFactory {

    private final DocFactory factory;

    public CommandFactory(DocFactory factory) {
        this.factory = factory;
    }

    public AddDocumentCommand addCommand(String title, String content,
                                                String author, String format) {
        DocBuilder newBuilder = new DocBuilder().setTitle(title)
                .setContent(content).setAuthor(author).setFormat(format);
        return new AddDocumentCommand(factory, newBuilder);
    }

    public RemoveDocumentCommand removeCommand(int index) {
        return new RemoveDocumentCommand(factory, index);
    }

    public DeleteAllDocumentsCommand deleteAllCommand() {
        return new DeleteAllDocumentsCommand(factory);
    }

    public UpdateDocumentCommand updateCommand(int index, String title, String content,
                                               String author, String format) {
        DocBuilder builder = new DocBuilder();
        Document updated = builder.setTitle(title).setContent(content)
                .setAuthor(author).setFormat(format).build();
        return new UpdateDocumentCommand(factory, index, updated);
    }

    public boolean hasDocuments() {
        return factory.getSize() <= 0;
    }

    public void printAllDocuments() {
        factory.printAllLinks();
    }

    public UndoCommand undoCommand(int index) {
        return new UndoCommand(factory, index);
    }
}

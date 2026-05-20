package laba;

public class AddDocumentCommand implements Command{
    private final DocFactory factory;

    private final DocBuilder builder;

    private Document document;

    private int addIndex;

    public AddDocumentCommand(DocFactory factory, DocBuilder builder) {
        this.factory = factory;
        this.builder = builder;
    }

    @Override
    public void execute() {
        document = builder.build();
        factory.addDocument(document);
        addIndex = factory.getSize() - 1;
    }
}

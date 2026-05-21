package laba;

public class AddDocumentCommand implements Command{
    private final DocFactory factory;

    private final DocBuilder builder;

    public AddDocumentCommand(DocFactory factory, DocBuilder builder) {
        this.factory = factory;
        this.builder = builder;
    }

    @Override
    public void execute() {
        Document document = builder.build();
        factory.addDocument(document);
    }
}

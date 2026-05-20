package laba;

public class DeleteAllDocumentsCommand implements Command {
    private final DocFactory factory;

    public DeleteAllDocumentsCommand(DocFactory factory) {
        this.factory = factory;
    }

    @Override
    public void execute() {
        int size = factory.getSize();
        if (size > 0) {

            factory.deleteAllLinks();
        }
    }
}

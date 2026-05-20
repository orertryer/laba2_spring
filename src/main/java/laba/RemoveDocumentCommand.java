package laba;

public class RemoveDocumentCommand implements Command {
    private final DocFactory factory;

    private final int index;

    public RemoveDocumentCommand(DocFactory factory, int index) {
        this.factory = factory;
        this.index = index;
    }

    @Override
    public void execute() {
        if (index >= 0 && index < factory.getSize()) {
            factory.remove(index);
        }
    }
}

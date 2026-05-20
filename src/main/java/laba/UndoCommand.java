package laba;

public class UndoCommand implements Command {
    private final DocFactory factory;
    private final int index;

    public UndoCommand(DocFactory factory, int index) {
        this.factory = factory;
        this.index = index;
    }

    @Override
    public void execute() {
        if (factory.undo(index)) {
            System.out.println("Document " + (index + 1) + " restored to previous state");
        } else {
            System.out.println("Cant undo - no previous state");
        }
    }
}

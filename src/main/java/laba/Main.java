package laba; //TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Scanner;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppCfg.class);

        CommandFactory commandFactory = context.getBean(CommandFactory.class);
        CommandExecutor executor = context.getBean(CommandExecutor.class);

        Scanner userInput = new Scanner(System.in);

        int n = 0;

        while (n != 1) {
            printInfo();
            String userChoice = userInput.nextLine();
            switch (userChoice) {
                case "1":
                    System.out.println("Enter file name: ");
                    String title = userInput.nextLine();
                    System.out.println("Enter a line to write to the document: ");
                    String content = userInput.nextLine();
                    System.out.println("Enter the author: ");
                    String author = userInput.nextLine();
                    System.out.println("Enter document format: ");
                    String format = userInput.nextLine();

                    executor.executeCommand(commandFactory.addCommand(title, content,
                            author, format));

                    break;
                case "2":
                    if (commandFactory.hasDocuments()) {
                        System.out.println("No documents!");
                        break;
                    }
                    System.out.println("Delete one document, they are numbered");
                    commandFactory.printAllDocuments();

                    int removeChoice = userInput.nextInt();
                    userInput.nextLine();

                    executor.executeCommand(commandFactory.removeCommand(removeChoice - 1));
                    break;
                case "3":
                    if (commandFactory.hasDocuments()) {
                        System.out.println("No documents!");
                        break;
                    }

                    executor.executeCommand(commandFactory.deleteAllCommand());
                    break;
                case "4":
                    commandFactory.printAllDocuments();
                    break;
                case "5":
                    if (commandFactory.hasDocuments()) {
                        System.out.println("No documents!");
                        break;
                    }
                    System.out.println("Select a document to edit: ");
                    commandFactory.printAllDocuments();

                    int updateChoice = userInput.nextInt();
                    userInput.nextLine();

                    System.out.println("Enter a new file name: ");
                    String titleNew = userInput.nextLine();
                    System.out.println("Enter a new line to write to the document: ");
                    String contentNew = userInput.nextLine();
                    System.out.println("Enter the author: ");
                    String authorNew = userInput.nextLine();
                    System.out.println("Enter document format: ");
                    String formatNew = userInput.nextLine();

                    executor.executeCommand(commandFactory.updateCommand(updateChoice - 1,
                            titleNew, contentNew, authorNew, formatNew));
                    break;
                case "6":
                    if (commandFactory.hasDocuments()) {
                        System.out.println("No documents!");
                        break;
                    }
                    commandFactory.printAllDocuments();

                    System.out.println("Select document number to undo: ");

                    int undoIndex = userInput.nextInt();
                    userInput.nextLine();

                    executor.executeCommand(commandFactory.undoCommand(undoIndex - 1));
                    break;
                case "0":
                    n = 1;
                    break;
                default:
                    System.out.println("Incorrect input");
                    break;
            }

        }

        userInput.close();
        context.close();
    }

    public static void printInfo() {
        String info = """
                1 - Add a document to the factory
                2 - Delete a document from the factory
                3 - Delete all documents from the factory
                4 - Print all links in the factory
                5 - Edit the document
                6 - Undo last update
                0 - Terminate the program""";
        System.out.println(info);
    }
}

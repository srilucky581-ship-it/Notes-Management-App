
import java.util.ArrayList;
import java.util.Scanner;

class Note {
    String title;
    String content;

    Note(String title, String content) {
        this.title = title;
        this.content = content;
    }

    void display() {
        System.out.println("\nTitle: " + title);
        System.out.println("Content: " + content);
        System.out.println("----------------------");
    }
}

public class NotesManagementApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Note> notes = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n--- Notes Management App ---");
            System.out.println("1. Add Note");
            System.out.println("2. View All Notes");
            System.out.println("3. Search Note");
            System.out.println("4. Delete Note");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Note Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Note Content: ");
                    String content = sc.nextLine();

                    notes.add(new Note(title, content));
                    System.out.println("Note Added Successfully!");
                    break;

                case 2:
                    if (notes.isEmpty()) {
                        System.out.println("No Notes Found.");
                    } else {
                        for (Note n : notes) {
                            n.display();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Title to Search: ");
                    String search = sc.nextLine();

                    boolean found = false;

                    for (Note n : notes) {
                        if (n.title.equalsIgnoreCase(search)) {
                            n.display();
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Note Not Found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Title to Delete: ");
                    String deleteTitle = sc.nextLine();

                    boolean removed = notes.removeIf(
                        n -> n.title.equalsIgnoreCase(deleteTitle)
                    );

                    if (removed) {
                        System.out.println("Note Deleted Successfully!");
                    } else {
                        System.out.println("Note Not Found.");
                    }
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}

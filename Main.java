import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Library lib = new Library();
        User user = new User(1, "Indra");
        System.out.println("User: " + user.name);

        // Add books
        lib.addBook(new Book(1, "Java Basics"));
        lib.addBook(new Book(2, "OOP Concepts"));
        lib.addBook(new Book(3, "Data Structures"));

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. Show Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    lib.showBooks();
                    break;
                case 2:
                    lib.showBooks();
                    System.out.print("Enter Book ID: ");
                    int id1 = sc.nextInt();
                    lib.issueBook(id1);
                    break;
                case 3:
                    System.out.print("Enter Book ID: ");
                    int id2 = sc.nextInt();
                    lib.returnBook(id2);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
                    System.out.println("Book issued successfully!");
            }
        }
    }
}
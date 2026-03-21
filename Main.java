import java.util.*;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        library.addBook(new Book(1, "Java Basics", "James Gosling"));
        library.addBook(new Book(2, "OOP Concepts", "Bjarne Stroustrup"));

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Show Available Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Show Issued Books");
            System.out.println("5. Exit");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    library.displayAvailableBooks();
                    break;
                case 2:
                    System.out.print("Enter Book ID: ");
                    library.issueBook(sc.nextInt());
                    break;
                case 3:
                    System.out.print("Enter Book ID: ");
                    library.returnBook(sc.nextInt());
                    break;
                case 4:
                    library.displayIssuedBooks();
                    break;
            }
        } while (choice != 5);
    }
}

import java.util.*;

class Library {
    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void displayAvailableBooks() {
        for (Book b : books) {
            if (b.isAvailable()) {
                System.out.println(b.getId() + " - " + b.getTitle());
            }
        }
    }

    public void displayIssuedBooks() {
        for (Book b : books) {
            if (!b.isAvailable()) {
                System.out.println(b.getId() + " - " + b.getTitle());
            }
        }
    }

    public void issueBook(int id) {
        for (Book b : books) {
            if (b.getId() == id && b.isAvailable()) {
                b.issueBook();
                System.out.println("Book Issued Successfully");
                return;
            }
        }
        System.out.println("Book not available");
    }

    public void returnBook(int id) {
        for (Book b : books) {
            if (b.getId() == id && !b.isAvailable()) {
                b.returnBook();
                System.out.println("Book Returned Successfully");
                return;
            }
        }
        System.out.println("Invalid Book ID");
    }
}

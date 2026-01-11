import java.util.Scanner;

/* =======================
   Book Class
   ======================= */
class Book {
    private int bookId;
    private String title;
    private String author;
    private boolean isAvailable;

    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    public int getBookId() {
        return bookId;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void issueBook() {
        isAvailable = false;
    }

    public void returnBook() {
        isAvailable = true;
    }

    public void displayBook() {
        System.out.println(
            "ID: " + bookId +
            ", Title: " + title +
            ", Author: " + author +
            ", Available: " + isAvailable
        );
    }
}

/* =======================
   Parent Class (Inheritance)
   ======================= */
class Person {
    protected int id;
    protected String name;

    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void displayInfo() {
        System.out.println("ID: " + id + ", Name: " + name);
    }
}

/* =======================
   Member Class (Inheritance + Polymorphism)
   ======================= */
class Member extends Person {

    public Member(int memberId, String name) {
        super(memberId, name);
    }

    @Override
    public void displayInfo() {
        System.out.println("Member ID: " + id + ", Name: " + name);
    }
}

/* =======================
   Library Class
   ======================= */
class Library {
    private Book[] books = new Book[50];
    private int bookCount = 0;

    public void addBook(Book book) {
        books[bookCount++] = book;
    }

    public void displayAvailableBooks() {
        System.out.println("\n--- Available Books ---");
        for (int i = 0; i < bookCount; i++) {
            if (books[i].isAvailable()) {
                books[i].displayBook();
            }
        }
    }

    public void displayIssuedBooks() {
        System.out.println("\n--- Issued Books ---");
        for (int i = 0; i < bookCount; i++) {
            if (!books[i].isAvailable()) {
                books[i].displayBook();
            }
        }
    }

    public void issueBook(int bookId) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getBookId() == bookId && books[i].isAvailable()) {
                books[i].issueBook();
                System.out.println("Book issued successfully.");
                return;
            }
        }
        System.out.println("Book not available or invalid ID.");
    }

    public void returnBook(int bookId) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getBookId() == bookId && !books[i].isAvailable()) {
                books[i].returnBook();
                System.out.println("Book returned successfully.");
                return;
            }
        }
        System.out.println("Invalid return request.");
    }
}

/* =======================
   Main Class
   ======================= */
public class LibraryManagementSystem {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Library library = new Library();

        // Adding sample books
        library.addBook(new Book(1, "Java Programming", "James Gosling"));
        library.addBook(new Book(2, "Clean Code", "Robert C. Martin"));
        library.addBook(new Book(3, "Effective Java", "Joshua Bloch"));

        // Creating a member
        Member member = new Member(101, "Mani");
        member.displayInfo();

        int choice;

        do {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Display Available Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Display Issued Books");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    library.displayAvailableBooks();
                    break;
                case 2:
                    System.out.print("Enter Book ID to issue: ");
                    library.issueBook(scanner.nextInt());
                    break;
                case 3:
                    System.out.print("Enter Book ID to return: ");
                    library.returnBook(scanner.nextInt());
                    break;
                case 4:
                    library.displayIssuedBooks();
                    break;
                case 5:
                    System.out.println("Exiting Library Management System...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);

        scanner.close();
    }
}

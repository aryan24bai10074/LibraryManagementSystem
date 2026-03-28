import com.library.model.Book;
import com.library.model.Member;
import com.library.service.LibraryService;
import com.library.service.TransactionService;
import java.util.Scanner;

public class Main {
    private static LibraryService libraryService = new LibraryService();
    private static TransactionService transactionService = new TransactionService(libraryService);
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("  LIBRARY MANAGEMENT SYSTEM");
        System.out.println("=================================");

        // Add some sample data
        initializeSampleData();

        boolean running = true;

        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    bookManagementMenu();
                    break;
                case 2:
                    memberManagementMenu();
                    break;
                case 3:
                    transactionMenu();
                    break;
                case 4:
                    displayReports();
                    break;
                case 5:
                    System.out.println("Thank you for using Library Management System!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Book Management");
        System.out.println("2. Member Management");
        System.out.println("3. Transactions (Issue/Return)");
        System.out.println("4. View Reports");
        System.out.println("5. Exit");
    }

    private static void bookManagementMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n=== BOOK MANAGEMENT ===");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book");
            System.out.println("4. View All Books");
            System.out.println("5. Update Book Quantity");
            System.out.println("6. Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    removeBook();
                    break;
                case 3:
                    searchBook();
                    break;
                case 4:
                    libraryService.displayAllBooks();
                    break;
                case 5:
                    updateBookQuantity();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void memberManagementMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n=== MEMBER MANAGEMENT ===");
            System.out.println("1. Add Member");
            System.out.println("2. Remove Member");
            System.out.println("3. Search Member");
            System.out.println("4. View All Members");
            System.out.println("5. Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addMember();
                    break;
                case 2:
                    removeMember();
                    break;
                case 3:
                    searchMember();
                    break;
                case 4:
                    libraryService.displayAllMembers();
                    break;
                case 5:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void transactionMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n=== TRANSACTIONS ===");
            System.out.println("1. Issue Book");
            System.out.println("2. Return Book");
            System.out.println("3. View All Transactions");
            System.out.println("4. View Member Transactions");
            System.out.println("5. View Overdue Books");
            System.out.println("6. Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    issueBook();
                    break;
                case 2:
                    returnBook();
                    break;
                case 3:
                    transactionService.displayAllTransactions();
                    break;
                case 4:
                    viewMemberTransactions();
                    break;
                case 5:
                    transactionService.displayOverdueBooks();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void displayReports() {
        System.out.println("\n=== REPORTS ===");
        System.out.println("Total Books: " + libraryService.getAllBooks().size());
        System.out.println("Total Members: " + libraryService.getAllMembers().size());
        transactionService.displayOverdueBooks();
    }

    // Book Management Methods
    private static void addBook() {
        System.out.println("\n--- Add New Book ---");
        String bookId = getStringInput("Enter Book ID: ");

        if (libraryService.findBook(bookId) != null) {
            System.out.println("Book with this ID already exists!");
            return;
        }

        String title = getStringInput("Enter Title: ");
        String author = getStringInput("Enter Author: ");
        String isbn = getStringInput("Enter ISBN: ");
        int quantity = getIntInput("Enter Quantity: ");

        Book book = new Book(bookId, title, author, isbn, quantity);

        if (libraryService.addBook(book)) {
            System.out.println("Book added successfully!");
        } else {
            System.out.println("Failed to add book!");
        }
    }

    private static void removeBook() {
        String bookId = getStringInput("Enter Book ID to remove: ");
        Book book = libraryService.findBook(bookId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        System.out.println("Book found: " + book.getTitle());
        String confirm = getStringInput("Are you sure you want to remove this book? (yes/no): ");

        if (confirm.equalsIgnoreCase("yes")) {
            if (libraryService.removeBook(bookId)) {
                System.out.println("Book removed successfully!");
            } else {
                System.out.println("Failed to remove book!");
            }
        } else {
            System.out.println("Operation cancelled.");
        }
    }

    private static void searchBook() {
        System.out.println("\n--- Search Book ---");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Title");

        int choice = getIntInput("Enter your choice: ");

        if (choice == 1) {
            String bookId = getStringInput("Enter Book ID: ");
            Book book = libraryService.findBook(bookId);
            if (book != null) {
                System.out.println(book);
            } else {
                System.out.println("Book not found!");
            }
        } else if (choice == 2) {
            String title = getStringInput("Enter Title: ");
            Book book = libraryService.findBookByTitle(title);
            if (book != null) {
                System.out.println(book);
            } else {
                System.out.println("Book not found!");
            }
        } else {
            System.out.println("Invalid choice!");
        }
    }

    private static void updateBookQuantity() {
        String bookId = getStringInput("Enter Book ID: ");
        Book book = libraryService.findBook(bookId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        System.out.println("Current quantity: " + book.getQuantity());
        int newQuantity = getIntInput("Enter new quantity: ");

        if (libraryService.updateBookQuantity(bookId, newQuantity)) {
            System.out.println("Quantity updated successfully!");
        } else {
            System.out.println("Failed to update quantity!");
        }
    }

    // Member Management Methods
    private static void addMember() {
        System.out.println("\n--- Add New Member ---");
        String memberId = getStringInput("Enter Member ID: ");

        if (libraryService.findMember(memberId) != null) {
            System.out.println("Member with this ID already exists!");
            return;
        }

        String name = getStringInput("Enter Name: ");
        String email = getStringInput("Enter Email: ");
        String phone = getStringInput("Enter Phone: ");

        Member member = new Member(memberId, name, email, phone);

        if (libraryService.addMember(member)) {
            System.out.println("Member added successfully!");
        } else {
            System.out.println("Failed to add member!");
        }
    }

    private static void removeMember() {
        String memberId = getStringInput("Enter Member ID to remove: ");
        Member member = libraryService.findMember(memberId);

        if (member == null) {
            System.out.println("Member not found!");
            return;
        }

        if (member.getBorrowedBooksCount() > 0) {
            System.out.println("Cannot remove member. Member has " +
                    member.getBorrowedBooksCount() + " books to return!");
            return;
        }

        System.out.println("Member found: " + member.getName());
        String confirm = getStringInput("Are you sure you want to remove this member? (yes/no): ");

        if (confirm.equalsIgnoreCase("yes")) {
            if (libraryService.removeMember(memberId)) {
                System.out.println("Member removed successfully!");
            } else {
                System.out.println("Failed to remove member!");
            }
        } else {
            System.out.println("Operation cancelled.");
        }
    }

    private static void searchMember() {
        System.out.println("\n--- Search Member ---");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");

        int choice = getIntInput("Enter your choice: ");

        if (choice == 1) {
            String memberId = getStringInput("Enter Member ID: ");
            Member member = libraryService.findMember(memberId);
            if (member != null) {
                System.out.println(member);
            } else {
                System.out.println("Member not found!");
            }
        } else if (choice == 2) {
            String name = getStringInput("Enter Name: ");
            Member member = libraryService.findMemberByName(name);
            if (member != null) {
                System.out.println(member);
            } else {
                System.out.println("Member not found!");
            }
        } else {
            System.out.println("Invalid choice!");
        }
    }

    // Transaction Methods
    private static void issueBook() {
        System.out.println("\n--- Issue Book ---");
        String bookId = getStringInput("Enter Book ID: ");
        String memberId = getStringInput("Enter Member ID: ");
        int days = getIntInput("Enter number of days to borrow (default 14): ");

        if (days <= 0) days = 14;

        transactionService.issueBook(bookId, memberId, days);
    }

    private static void returnBook() {
        System.out.println("\n--- Return Book ---");
        String bookId = getStringInput("Enter Book ID: ");
        String memberId = getStringInput("Enter Member ID: ");

        transactionService.returnBook(bookId, memberId);
    }

    private static void viewMemberTransactions() {
        String memberId = getStringInput("Enter Member ID: ");
        transactionService.displayMemberTransactions(memberId);
    }

    // Helper Methods
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Please enter a number: ");
            scanner.next();
        }
        int number = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return number;
    }

    private static void initializeSampleData() {
        // Add sample books
        Book book1 = new Book("B001", "The Great Gatsby", "F. Scott Fitzgerald", "978-0-7432-7356-5", 5);
        Book book2 = new Book("B002", "To Kill a Mockingbird", "Harper Lee", "978-0-06-112008-4", 3);
        Book book3 = new Book("B003", "1984", "George Orwell", "978-0-452-28423-4", 4);
        Book book4 = new Book("B004", "Pride and Prejudice", "Jane Austen", "978-0-14-143951-8", 2);

        libraryService.addBook(book1);
        libraryService.addBook(book2);
        libraryService.addBook(book3);
        libraryService.addBook(book4);

        // Add sample members
        Member member1 = new Member("M001", "John Doe", "john@email.com", "1234567890");
        Member member2 = new Member("M002", "Jane Smith", "jane@email.com", "0987654321");

        libraryService.addMember(member1);
        libraryService.addMember(member2);

        System.out.println("Sample data initialized!");
        System.out.println("Books Added: 4");
        System.out.println("Members Added: 2");
    }
}
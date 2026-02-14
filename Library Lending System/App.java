import java.util.*;

class Library {
    private int lib_id;
    private String lib_name;
    private List<Book> books;
    private List<Borrower> borrowers;

    public Library(int lib_id, String lib_name) {
        this.books = new ArrayList<>();
        this.borrowers = new ArrayList<>();
        this.lib_id = lib_id;
        this.lib_name = lib_name;
    }

    public int getId() {
        return this.lib_id;
    }

    public String getName() {
        return lib_name;
    }

    public List<Borrower> getBorrowers() {
        return borrowers;
    }

    public void addBorrower(Borrower b) {
        borrowers.add(b);
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books to display");
            return;
        }

        System.out.println("Displaying all books");
        for (Book b : books) {
            System.out.println("Book id : " + b.getBook_id());
            System.out.println("Book name : " + b.getBook_name());
            System.out.println("Book author : " + b.getBook_author());
            System.out.println("Book copy id : " + b.getCopy_id());
            System.out.println("------------------------------------");

        }
    }

    public void updateBooks(List<Book> books) {
        this.books.addAll(books);
    }

    public Book returnBook(int book_id) {
        Book found = null;
        for (Book b : books) {
            if (b.getBook_id() == book_id) {
                found = b;
            }
        }

        return found;

    }
}

class Book {

    private int book_id;
    private String book_name;
    private String book_author;
    private String copy_id;

    public Book(int book_id, String book_name, String book_author, String copy_id) {
        this.book_id = book_id;
        this.book_name = book_name;
        this.book_author = book_author;
        this.copy_id = copy_id;
    }

    public int getBook_id() {
        return book_id;
    }

    public String getBook_name() {
        return book_name;
    }

    public String getBook_author() {
        return book_author;
    }

    public String getCopy_id() {
        return copy_id;
    }

}

class Borrower {

    private int borrower_id;
    private String name;
    private boolean is_member;
    private List<LendRecord> borrow_history;

    public Borrower(int borrower_id, String name) {
        this.borrower_id = borrower_id;
        this.name = name;
        this.is_member = true;
        this.borrow_history = new ArrayList<>();
    }

    public int getBorrower_id() {
        return borrower_id;
    }

    public String getName() {
        return name;
    }

    public boolean isIs_member() {
        return is_member;
    }

    public List<LendRecord> getBorrow_history() {
        return borrow_history;
    }

    public void updateLendRecord(LendRecord l) {
        borrow_history.add(l);
    }

    public void displayLendRecord() {
        if (borrow_history.isEmpty()) {
            System.out.println("No history found.");
            return;
        }

        for (LendRecord l : borrow_history) {
            System.out.println("Lend id : " + l.getLend_id());
            System.out.println("Book name : " + l.getbook().getBook_name());
            System.out.println("Borrower name : " + this.name);
            System.out.println("Lended at : " + l.getLendedAt());
            System.out.println("Due at : " + l.getDueAt());
        }

    }
}

class LendRecord {

    private int lend_id;
    private Book book;
    private Borrower borrower;
    private String lended_at;
    private String due_at;

    public LendRecord(int lend_id, Book book, Borrower borrower, String lended_at, String due_at) {
        this.lend_id = lend_id;
        this.book = book;
        this.borrower = borrower;
        this.lended_at = lended_at;
        this.due_at = due_at;
    }

    public int getLend_id() {
        return lend_id;
    }

    public Book getbook() {
        return book;
    }

    public Borrower getBorrower() {
        return borrower;
    }

    public String getLendedAt() {
        return lended_at;
    }

    public String getDueAt() {
        return due_at;
    }
}

public class App {
    public static void main(String[] args) {

        System.out.println("LIBRARY BOOK LENDING SYSTEM");
        Scanner sc = new Scanner(System.in);
        System.out.println("Please create your libaray to continue");
        System.out.print("Enter library id : ");
        int lib_id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter library name : ");
        String lib_name = sc.nextLine();
        Library lib = new Library(lib_id, lib_name);
        System.out.println("Library " + lib_name + " created successfully with id " + lib_id);
        int cmd;
        while (true) {
            System.out.println("Choose : ");
            System.out.println("1. Add books");
            System.out.println("2. View books");
            System.out.println("3. Lend Book");
            System.out.println("4. History");
            cmd = sc.nextInt();
            if (cmd == 1) {
                System.out.println("Enter the number of books you are adding : ");
                int count = sc.nextInt();
                ArrayList<Book> list = new ArrayList<>();
                for (int i = 0; i < count; i++) {
                    System.out.printf("Enter details for book %d\n", i + 1);
                    System.out.println("Enter book id: ");
                    int book_id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter book name : ");
                    String book_name = sc.nextLine();
                    System.out.println("Enter book's author : ");
                    String book_author = sc.nextLine();
                    System.out.println("Enter book copy id: ");
                    String copy_id = sc.nextLine();
                    Book b = new Book(book_id, book_name, book_author, copy_id);
                    list.add(b);
                }
                lib.updateBooks(list);
                System.out.println("All books added succesfully");
            } else if (cmd == 2) {
                lib.displayBooks();
            } else if (cmd == 3) {
                System.out.println("Enter borrower's details : ");
                System.out.println("Borrower's id : ");
                int borrower_id = sc.nextInt();
                sc.nextLine();
                System.out.println("Borrower's name : ");
                String borrower_name = sc.nextLine();
                Borrower b1 = new Borrower(borrower_id, borrower_name);
                System.out.println("--------------------------------------");
                Book found;
                while (true) {
                    System.out.println("Enter the book id to borrow : ");
                    lib.displayBooks();
                    int target_book_id = sc.nextInt();
                    found = lib.returnBook(target_book_id);
                    if (found == null) {
                        System.out.println("Book not found");
                    } else {
                        System.out.println("Book found");
                        break;
                    }

                }
                System.out.println("Enter lend id : ");
                int lend_id = sc.nextInt();
                sc.nextLine();
                System.out.println("Enter lended at : ");
                String lended_at = sc.nextLine();
                System.out.println("Enter due at : ");
                String due_at = sc.nextLine();
                LendRecord l1 = new LendRecord(lend_id, found, b1, lended_at, due_at);
                b1.updateLendRecord(l1);
                lib.addBorrower(b1);
                System.out.println("Lend record created.");

            } else if (cmd == 4) {
                System.out.println("Lended Records : ");
                List<Borrower> b = lib.getBorrowers();

                if (b.isEmpty()) {
                    System.out.println("No borrowers found");
                    continue;
                }

                for (Borrower i : b) {
                    System.out.println("Borrower id : " + i.getBorrower_id());
                    System.out.println("Borrower Name : " + i.getName());
                    System.out.println();
                    for (LendRecord l : i.getBorrow_history()) {
                        System.out.println("Book name : " + l.getbook().getBook_name());
                        System.out.println("Lended at : " + l.getLendedAt());
                        System.out.println("Due at : " + l.getDueAt());
                        System.out.println();
                    }
                    System.out.println("----------------------------");

                }

            }
        }

    }

}

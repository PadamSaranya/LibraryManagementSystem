
public class Main {
    public static void main(String[] args) {

        Library library = new Library();

        // Creating books
        Book b1 = new Book(101, "Java Programming", "James Gosling");
        Book b2 = new Book(102, "Python Basics", "Guido van Rossum");
        Book b3 = new Book(103, "Data Structures", "Mark Allen");

        // Adding books
        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        // Creating member
        Member m1 = new Member(1, "Saranya");

        m1.displayMember();

        // Display all books
        library.displayBooks();

        // Searching and issuing a book
        Book selectedBook = library.searchBook(101);

        if (selectedBook != null) {
            Transaction t1 = new Transaction(selectedBook, m1);

            System.out.println("\n--- Issue Book ---");
            t1.issueBook();

            // Display after issue
            library.displayBooks();

            // Search book by title
            System.out.println("\n--- Search Book By Title ---");
            library.searchBookByTitle("Java Programming");
            library.searchBookByTitle("Python Basics");
            library.searchBookByTitle("C Programming");

            // Return book
            System.out.println("\n--- Return Book ---");
            t1.returnBook();
        } else {
            System.out.println("Book not found!");
        }

        // Final book status
        library.displayBooks();
    }
}

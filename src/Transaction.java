
public class Transaction {
    private Book book;
    private Member member;

    public Transaction(Book book, Member member) {
        this.book = book;
        this.member = member;
    }

    public void issueBook() {
        if (book.isAvailable()) {
            book.setAvailable(false);
            System.out.println(book.getTitle()
                    + " issued to " + member.getName());
        } else {
            System.out.println("Book is already issued!");
        }
    }

    public void returnBook() {
        if (!book.isAvailable()) {
            book.setAvailable(true);
            System.out.println(book.getTitle()
                    + " returned by " + member.getName());
        } else {
            System.out.println("Book was not issued!");
        }
    }
}

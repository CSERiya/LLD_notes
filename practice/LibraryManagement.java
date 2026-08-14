package practice;

import java.util.ArrayList;
import java.util.List;

class Book {
    private String id;
    private Member issuedTo;
    private boolean isIssued;

    public Book(String id) {
        this.id = id;
        this.isIssued = false;
    }

    public String getId() {
        return this.id;
    }

    public boolean isIssued() {
        return this.isIssued;
    }

    public Member getIssuedTo() {
        return this.issuedTo;
    }

    public void assignTo(Member m) {
        this.isIssued = true;
        this.issuedTo = m;
    }

    public void release() {
        this.isIssued = false;
        this.issuedTo = null;
    }
}

class Member {
    private String id;

    public Member(String id) {
        this.id = id;
    }

    public void issueBook(Book book) {
        if (book == null || book.isIssued())
            return;

        book.assignTo(this);
        System.out.println("Book " + book.getId() + " issued to member " + id);
    }

    public void returnBook(Book book) {
        if (book == null || !book.isIssued())
            return;
        if (book.getIssuedTo() != this)
            return;

        book.release();
        System.out.println("Book " + book.getId() + " returnrd.");
    }
}

class Library {
    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        if (book != null)
            books.add(book);
    }

    public List<Book> getBooks() {
        return books;
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        Library lib = new Library();

        Book b1 = new Book("B1");
        Book b2 = new Book("B2");

        lib.addBook(b1);
        lib.addBook(b2);

        Member m = new Member("M1");

        m.issueBook(b1);
        m.returnBook(b1);
    }
}

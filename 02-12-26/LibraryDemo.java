class Book {
    int bookId;
    String title;
    String author;
    Book(int bookId) {
        this(bookId, "Unknown");
    }
    Book(int bookId, String title) {
        this(bookId, title, "Unknown");
    }
    Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
    }
    void display() {
        System.out.println(bookId + " | " +
                title + " | " + author);
    }
}
class Member {
    String name;
    Member(String name) {
        this.name = name;
    }
    void borrow(Book b) {
        System.out.println(name + " borrowed: " + b.title);
    }
    void borrow(Book b, int days) {
        System.out.println(name + " borrowed " +
                b.title + " for " + days + " days");
    }
    void borrow(Book... books) {
        System.out.println(name + " borrowed multiple books:");
        for (Book b : books) {
            System.out.println(b.title);
        }
    }
    long calculateFine(int days) {
        return days * 5L;
    }
    long calculateFine(long milliseconds) {
        long days = milliseconds / 86400000L;
        if (milliseconds % 86400000L != 0) {
            days++;
        }
        return calculateFine((int) days);
    }
    long calculateFine(int days, boolean isPremiumMember) {
        long fine = calculateFine(days);
        return isPremiumMember ? fine / 2 : fine;
    }
}
public class LibraryDemo {
    public static void main(String[] args) {
        Book b1 = new Book(101, "Java", "James");
        Book b2 = new Book(102, "Python");
        Book b3 = new Book(103);
        Member m = new Member("Arun");
        System.out.println("Book Details:");
        b1.display();
        b2.display();
        b3.display();
        System.out.println("\nBorrow Operations:");
        m.borrow(b1);
        m.borrow(b2, 10);
        m.borrow(b1, b2, b3);
        System.out.println("\nFine Calculation:");
        System.out.println("Fine for 3 days: Rs. " +
                m.calculateFine(3));
        System.out.println("Fine for milliseconds: Rs. " +
                m.calculateFine(172800000L));
        System.out.println("Premium Fine: Rs. " +
                m.calculateFine(4, true));
    }
}

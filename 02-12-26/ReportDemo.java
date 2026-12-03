class Report {
    String title;
    String author;
    int pages;
    String format;
    boolean colour;
    Report(String title) {
        this(title, "Unknown");
    }
    Report(String title, String author) {
        this(title, author, 1);
    }
    Report(String title, String author, int pages) {
        this(title, author, pages, "PDF");
    }
    Report(String title, String author, int pages,
           String format) {
        this(title, author, pages, format, false);
    }
    Report(String title, String author, int pages,
           String format, boolean colour) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.format = format;
        this.colour = colour;
    }
    private Report(String title, String author, int pages,
                   String format, boolean colour,
                   boolean internal) {

        this(title, author, pages, format, colour);
    }
    static Report quick(String title) {
        return new Report(title, "Unknown", 1,
                          "PDF", false, true);
    }
    static Report full(String title, String author,
                       int pages) {
        return new Report(title, author, pages,
                          "PDF", false, true);
    }
    static class Builder {
        String title;
        String author = "Unknown";
        int pages = 1;
        String format = "PDF";
        boolean colour = false;
        Builder(String title) {
            this.title = title;
        }
        Builder author(String author) {
            this.author = author;
            return this;
        }
        Builder pages(int pages) {
            this.pages = pages;
            return this;
        }
        Builder format(String format) {
            this.format = format;
            return this;
        }
        Builder colour(boolean colour) {
            this.colour = colour;
            return this;
        }
        Report build() {
            return new Report(title, author, pages,
                              format, colour);
        }
    }
    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
        System.out.println("Format: " + format);
        System.out.println("Colour: " + colour);
        System.out.println();
    }
}
public class ReportDemo {
    public static void main(String[] args) {
        Report r1 = new Report(
                "Java Report", "Arun", 20,
                "PDF", true);
        Report r2 = Report.full(
                "Java Report", "Arun", 20);
        Report r3 = new Report.Builder("Java Report")
                .author("Arun")
                .pages(20)
                .format("PDF")
                .colour(true)
                .build();
        System.out.println("Telescoping Constructor:");
        r1.display();
        System.out.println("Static Factory Method:");
        r2.display();
        System.out.println("Builder Pattern:");
        r3.display();
    }
}

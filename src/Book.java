class Book {

    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public void printInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println();
    }
    public static void main(String[] args) {

        Book b1 = new Book("Java", "James", 100);
        Book b2 = new Book("Python", "Guido", 120);
        Book b3 = new Book("C++", "Bjarne", 150);

        Book[] books = {b1, b2, b3};

        System.out.println("===== LIST OF BOOKS =====\n");

        for (int i = 0; i < books.length; i++) {
            books[i].printInfo();
        }
    }
}
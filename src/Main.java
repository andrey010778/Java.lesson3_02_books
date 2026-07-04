public class Main {
    public static void main(String[] args) {
        Book[] books = {
                new Book("978-1", "Clean Code", "Robert Miller", 464),
                new Book("978-2", "Java Basic", "ITMO", 220),
                new Book ("978-3", "Algorithms", "Sedgewick", 690 )
        };

        int totalPages = 0;
        double totalHours = 0;
        for (Book book : books) {
            book.printInfo();
            totalPages = totalPages + book.getPages();
            totalHours = totalHours + book.getReadingHours();

        }
        System.out.println("Total pages: " + totalPages);
        System.out.println("Approx reading hours: " + totalHours);

    }

}
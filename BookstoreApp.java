import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class BookstoreApp {

    public static void main(String[] args) {

        try {
            File file = new File("books.txt");
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] data = line.split(",");

                String title = data[0];
                String author = data[1];
                String publisher = data[2];
                int year = Integer.parseInt(data[3]);
                double price = Double.parseDouble(data[4]);

                Book book = new Book(title, author, publisher, year, price);
                book.displayBook();
            }

            scanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found. Please make sure books.txt exists.");
        }
    }
}

// NOT public anymore
class Book {

    private String title;
    private String author;
    private String publisher;
    private int yearOfPublication;
    private double price;

    public Book(String title, String author, String publisher, int yearOfPublication, double price) {
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.yearOfPublication = yearOfPublication;
        this.price = price;
    }

    public void displayBook() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Publisher: " + publisher);
        System.out.println("Year: " + yearOfPublication);
        System.out.println("Price: $" + price);
        System.out.println("--------------------------");
    }
}

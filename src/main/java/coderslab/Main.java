package coderslab;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Book> books = Arrays.asList(
                new Book("title1", "author1", 2023),
                new Book("title2", "author3", 2008),
                new Book("title3", "author4", 1990)
        );

        Library library = new Library(books);
        System.out.println(books.get(0).toString());
        library.borrowBook("title1", "author1");
        System.out.println(books.get(0).toString());
        library.returnBook("title1", "author1");
        System.out.println(books.get(0).toString());


    }
}

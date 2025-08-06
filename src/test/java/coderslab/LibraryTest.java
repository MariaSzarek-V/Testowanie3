package coderslab;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LibraryTest {

    @Test
    public void testSearchByTitle(){

        List<Book> books = Arrays.asList(
                new Book("Title3", "Author1", 2019),
                new Book ("Title2", "Author2", 2023),
                new Book("Title3", "Author3", 2024)
        );
        Library library = new Library(books);
// wyszukianie istniejacej w bibliotece
        List<Book> foundedBooks = library.searchByTitle("Title3");
        assertEquals(2, foundedBooks.size(), "2 books founded");

// wyszukanie ktorej nie ma
        foundedBooks = library.searchByTitle("Title000");
        assertTrue(foundedBooks.isEmpty(), "no books with title 'Title000' founded");

//wyszukanie z pustym ciagiem jako tytulem
        foundedBooks = library.searchByTitle("");
        assertTrue(foundedBooks.isEmpty(), "no books with title '' founded");

        // wyszukanie gdy w bibliotece nie ma ksiazek
        List<Book> emptyLibrary = new ArrayList<>();
        library = new Library(emptyLibrary);
        foundedBooks = library.searchByTitle("Title3");
        assertTrue(foundedBooks.isEmpty(), "0 books founded");


    }

    @Test
    public void testBorrowBook(){

        //given
        List<Book> books = Arrays.asList(
                new Book("title1", "author1", 1234),
                new Book("title2", "author2", 1990),
                new Book("title3", "author3", 2024)
        );
        Library library = new Library(books);
        //when
        boolean borrowed = library.borrowBook("title1", "author1");
        //then

        assertTrue(borrowed, "book is borrowed");
        assertFalse(library.getBooks().get(0).getIsAvailable(),"book is not available");
    }

    @Test
    public void testReturnBook(){
        //given
        Book book = new Book("Title1", "Author1",  2000);
        List<Book> books = Arrays.asList(book);
        Library library = new Library(books);
        //when
        boolean borrowed = library.borrowBook("title1", "author1");
        boolean returned = library.returnBook("title1", "author1");
        //then
        assertTrue(returned, "book is returned");
        assertTrue(library.getBooks().get(0).getIsAvailable(),"book is available");
    }


}
package coderslab;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;

    public Library(List<Book> books) {
        this.books = books;
    }

    public List<Book> getBooks() {
        return books;
    }

    public List<Book> searchByTitle(String title){
        List<Book> result = new ArrayList<>();
        if (title == null || title.length() == 0){
            return result;
        }
        for (Book book : books) {
            if(book.getTitle().equalsIgnoreCase(title)){
                result.add(book);
            }
        }

        return result;

    }
    public boolean borrowBook(String title, String author){
        for (Book book : books) {
                if (book.getIsAvailable() && book.getTitle().equalsIgnoreCase(title) && book.getAuthor().equalsIgnoreCase(author)){
                    book.setIsAvailable(false);
                    return true;
                }
        } return false;
    }

    public boolean returnBook(String title, String author){
        for (Book book : books) {
            if (!book.getIsAvailable()&& book.getTitle().equalsIgnoreCase(title) && book.getAuthor().equalsIgnoreCase(author)){
                book.setIsAvailable(true);
                return true;
            }
        } return false;
    }

}

package packageBook;

import entity.Book;

public class Main {
    public static void main(String[] args) {
        BookHelper bookHelper = new BookHelper();
//        Book book = new Book();
//       book.setName("Тіні забутих предків");
//       book.setAuthor_id(1);
//       bookHelper.addBook(book);
//
//        Book book1 = new Book();
//        book1.setName("Тигролови");
//        book1.setAuthor_id(2);
//        bookHelper.addBook(book1);
//
//        Book book2 = new Book();
//        book2.setName("Енеїда");
//        book2.setAuthor_id(2);
//        bookHelper.addBook(book2);

        Book book = bookHelper.getBookById(3);
        System.out.println(book);
        System.out.println("----------------");

        bookHelper.getAllBooks().forEach(System.out::println);
    }
}

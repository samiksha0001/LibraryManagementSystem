package ui;

import java.util.Scanner;
import dao.BookDAO;
import model.Book;

public class MainMenu {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookDAO dao = new BookDAO();

        while (true) {

            System.out.println("===========");
            System.out.println("Library Management System");
            System.out.println("===========");

            System.out.println("1. Add Book");
            System.out.println("2. Search Book");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Book book = new Book();
                    System.out.println("Add Book");

                    System.out.print("Enter Book Title: ");
                    sc.nextLine();
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    book.setTitle(title);
                    book.setAuthor(author);
                    book.setQuantity(quantity);

                    boolean success = dao.addBook(book);

                    if (success) {
                        System.out.println("Book added successfully!");
                    } else {
                        System.out.println("Failed to add book.");
                    }

                    break;

                case 2:
                    System.out.println("Search Book");
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    Book searchedBook = dao.searchBookById(id);

                    if (searchedBook != null) {

                        System.out.println("Book found!");
                        System.out.println("ID: " + searchedBook.getId());
                        System.out.println("Title: " + searchedBook.getTitle());
                        System.out.println("Author: " + searchedBook.getAuthor());
                        System.out.println("Quantity: " + searchedBook.getQuantity());

                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 3:
                    System.out.println("Update Book");
                    System.out.print("Enter Book ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new title: ");
                    String newTitle = sc.nextLine();

                    System.out.print("Enter new author: ");
                    String newAuthor = sc.nextLine();

                    System.out.print("Enter new quantity: ");
                    int newQuantity = sc.nextInt();

                    Book updateBook = new Book();

                    updateBook.setId(updateId);
                    updateBook.setTitle(newTitle);
                    updateBook.setAuthor(newAuthor);
                    updateBook.setQuantity(newQuantity);

                    boolean updated = dao.updateBook(updateBook);

                    if (updated) {
                        System.out.println("Book updated successfully!");
                    } else {
                        System.out.println("Book not found or update failed.");
                    }

                    break;

                case 4:

                    System.out.println("Delete Book");
                    System.out.print("Enter Book ID to delete: ");
                    int deleteId = sc.nextInt();

                    boolean deleted = dao.deleteBook(deleteId);

                    if (deleted) {
                        System.out.println("Book deleted successfully!");
                    } else {
                        System.out.println("Book not found or deletion failed.");
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
                    sc.close();
                    break;
            }
        }
    }
}

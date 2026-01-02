package LibraryManagementSystem.service;

import LibraryManagementSystem.dao.BookDAO;
import LibraryManagementSystem.dto.Book;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

//import static LibraryManagementSystem.DatabaseService.conn;

public class BookService {
    Scanner sc = new Scanner(System.in);

    public void searchBySrNo(Connection conn) throws SQLException {
        System.out.println("Enter Serial No of Book: ");
        int srNo = sc.nextInt();

        BookDAO dao = new BookDAO();
        Book book = dao.getBooksBySrno(conn, srNo);

        if (book != null){
            System.out.println("**** Book Details ****");
            System.out.println("Sr. no : "+book.getsNo()+" Book Name: "+book.getBookName()
                    +" Author Name: "+book.getAuthorName());
        }else {
            System.out.println("No book for serial No "+ srNo+ " Found.");
        }

    }

    public void searchByAuthorName(Connection conn) throws SQLException {
        System.out.println("Enter Author Name of Book: ");
        sc.nextLine();
        String authorName = sc.nextLine();

        BookDAO dao = new BookDAO();
        Book book = dao.getBooksByAuthorName(conn, authorName);

        if (book != null){
            System.out.println("**** Book Details ****");
            System.out.println("Sr. no : "+book.getsNo()+" Book Name: "+book.getBookName()
                    +" Author Name: "+book.getAuthorName());
        }else {
            System.out.println("No book for Author Name "+ authorName+ " Found.");
        }

    }
}

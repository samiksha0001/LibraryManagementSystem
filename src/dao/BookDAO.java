
package dao;

import database.DBConnection;
import model.Book;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class BookDAO {
    
    public boolean addBook(Book book) {

    String sql = "INSERT INTO books(title, author, quantity) VALUES (?, ?, ?)";

    try {
        
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, book.getTitle());

        ps.setString(2, book.getAuthor());

        ps.setInt(3, book.getQuantity());

        int rows = ps.executeUpdate();

        ps.close();
        con.close();

        return rows > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
    
    public Book searchBookById(int id) {

    String sql = "SELECT * FROM books WHERE id = ?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            Book book = new Book();

            book.setId(rs.getInt("id"));
            book.setTitle(rs.getString("title"));
            book.setAuthor(rs.getString("author"));
            book.setQuantity(rs.getInt("quantity"));

            rs.close();
            ps.close();
            con.close();

            return book;
        }

        rs.close();
        ps.close();
        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}
    
    public boolean updateBook(Book book) {

    String sql = "UPDATE books SET title=?, author=?, quantity=? WHERE id=?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, book.getTitle());
        ps.setString(2, book.getAuthor());
        ps.setInt(3, book.getQuantity());
        ps.setInt(4, book.getId());

        int rows = ps.executeUpdate();

        ps.close();
        con.close();

        return rows > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
}
    
    public boolean deleteBook(int id) {

    String sql = "DELETE FROM books WHERE id=?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        ps.close();
        con.close();

        return rows > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
}
    
}

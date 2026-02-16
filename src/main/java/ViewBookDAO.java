import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ViewBookDAO {
    // Database connection parameters
    private static final String URL = "jdbc:mysql://localhost:3306/library_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Tanvi@2005";
    
    private Connection conn = null;
    private PreparedStatement pstmt = null;
    private ResultSet rs = null;
    
    /**
     * Creates a database connection
     */
    private Connection getConnection() throws SQLException, ClassNotFoundException {
        // Load the JDBC driver
        Class.forName("com.mysql.cj.jdbc.Driver");
        
        // Create and return the connection
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    
    /**
     * Gets all books from the database
     */
    public List<ViewBookBean> getAllBooks() throws SQLException, ClassNotFoundException {
        List<ViewBookBean> books = new ArrayList<>();
        
        try {
            // Get database connection
            conn = getConnection();
            
            // Query to get all books
            String sql = "SELECT * FROM books ORDER BY title";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            
            // Process result set
            while (rs.next()) {
                ViewBookBean book = new ViewBookBean();
                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setAuthor(rs.getString("author"));
                book.setAvailableCopies(rs.getInt("available_copies"));
                
                books.add(book);
            }
        } finally {
            // Close database resources
            closeResources();
        }
        
        return books;
    }
    
    /**
     * Closes all database resources
     */
    private void closeResources() {
        try {
            if (rs != null) rs.close();
            if (pstmt != null) pstmt.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
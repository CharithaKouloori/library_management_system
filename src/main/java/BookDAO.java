import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BookDAO {
    // Database connection parameters
    private static final String URL = "jdbc:mysql://localhost:3306/library_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Tanvi@2005";
    
    private Connection conn = null;
    private PreparedStatement pstmt = null;
    
    /**
     * Creates a database connection
     */
    private Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    
    /**
     * Adds a new book to the database
     */
    public boolean addBook(String title, String author, int availableCopies) throws SQLException, ClassNotFoundException {
        boolean result = false;
        
        try {
            conn = getConnection();
            
            String sql = "INSERT INTO books (title, author, available_copies) VALUES (?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, title);
            pstmt.setString(2, author);
            pstmt.setInt(3, availableCopies);
            
            int rowsAffected = pstmt.executeUpdate();
            result = (rowsAffected > 0);
        } finally {
            closeResources();
        }
        
        return result;
    }
    
    /**
     * Closes all database resources
     */
    private void closeResources() {
        try {
            if (pstmt != null) pstmt.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
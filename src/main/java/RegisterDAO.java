import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RegisterDAO {
    // Database connection parameters
    private static final String URL = "jdbc:mysql://localhost:3306/library_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Tanvi@2005";
    
    private Connection conn = null;
    private PreparedStatement pstmt = null;
    
    /**
     * Creates a database connection
     * 
     * @return Connection object to the database
     * @throws SQLException if a database error occurs
     * @throws ClassNotFoundException if the JDBC driver is not found
     */
    private Connection getConnection() throws SQLException, ClassNotFoundException {
        // Load the JDBC driver
        Class.forName("com.mysql.cj.jdbc.Driver");
        
        // Create and return the connection
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    
    /**
     * Registers a new student in the database
     * 
     * @param student the StudentBean containing student data
     * @return true if registration successful, false otherwise
     * @throws SQLException if a database error occurs
     * @throws ClassNotFoundException if the JDBC driver is not found
     */
    public boolean registerStudent(StudentBean student) throws SQLException, ClassNotFoundException {
        boolean result = false;
        
        try {
            // Get database connection
            conn = getConnection();
            
            // Insert new student
            String sql = "INSERT INTO students (roll_number, password, name) VALUES (?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, student.getRollNumber());
            pstmt.setString(2, student.getPassword());
            pstmt.setString(3, student.getName());
            
            int rowsAffected = pstmt.executeUpdate();
            result = (rowsAffected > 0);
        } finally {
            // Close database resources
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
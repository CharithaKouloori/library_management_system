import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginDAO {
    // Database connection parameters
    private static final String URL = "jdbc:mysql://localhost:3306/library_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Tanvi@2005";
    
    private Connection conn = null;
    private PreparedStatement pstmt = null;
    private ResultSet rs = null;
    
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
     * Validates a student user by checking credentials in the database
     * 
     * @param rollNumber the student's roll number
     * @param password the student's password
     * @return StudentBean with user details if valid, null if invalid
     * @throws SQLException if a database error occurs
     * @throws ClassNotFoundException if the JDBC driver is not found
     */
    public StudentBean validateStudent(String rollNumber, String password) throws SQLException, ClassNotFoundException {
        StudentBean student = null;
        
        try {
            // Get database connection
            conn = getConnection();
            
            // Check if it's a student login (using roll number)
            String sql = "SELECT * FROM students WHERE roll_number = ? AND password = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, rollNumber);
            pstmt.setString(2, password);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                student = new StudentBean();
                student.setRollNumber(rs.getString("roll_number"));
                student.setPassword(rs.getString("password"));
                student.setName(rs.getString("name"));
            }
        } finally {
            // Close database resources
            closeResources();
        }
        
        return student;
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
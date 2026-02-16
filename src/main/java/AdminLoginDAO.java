import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminLoginDAO {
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
     * Validates an admin user by checking credentials in the database
     * 
     * @param username the admin's username
     * @param password the admin's password
     * @return AdminBean with user details if valid, null if invalid
     * @throws SQLException if a database error occurs
     * @throws ClassNotFoundException if the JDBC driver is not found
     */
    public AdminBean validateAdmin(String username, String password) throws SQLException, ClassNotFoundException {
        AdminBean admin = null;
        
        try {
            // Get database connection
            conn = getConnection();
            
            // Check admin credentials - using the correct column names from your database
            String sql = "SELECT * FROM admins WHERE username = ? AND password = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                admin = new AdminBean();
                admin.setAdminId(rs.getString("username"));
                admin.setPassword(rs.getString("password"));
                admin.setName(rs.getString("name"));
            }
        } finally {
            // Close database resources
            closeResources();
        }
        
        return admin;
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
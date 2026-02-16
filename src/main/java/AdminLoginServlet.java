import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

public class AdminLoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    public AdminLoginServlet() {
        super();
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // Get form parameters
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        AdminLoginDAO adminLoginDAO = new AdminLoginDAO();
        
        try {
            // Validate admin credentials
            AdminBean admin = adminLoginDAO.validateAdmin(username, password);
            
            if (admin != null) {
                // Admin found - create session
                HttpSession session = request.getSession();
                session.setAttribute("userType", "admin");
                session.setAttribute("adminId", admin.getAdminId());
                session.setAttribute("adminName", admin.getName());
                
                // Redirect to admin dashboard page
                response.sendRedirect("admin-dashboard.html");
                return;
            }
            
            // If we reach here, login failed
            out.println("<html>");
            out.println("<head><title>Login Failed</title></head>");
            out.println("<body>");
            out.println("<h2>Admin Login Failed</h2>");
            out.println("<p>Invalid username or password.</p>");
            out.println("<a href='admin-portal.html'>Try Again</a>");
            out.println("</body>");
            out.println("</html>");
            
        } catch (Exception e) {
            out.println("<html>");
            out.println("<head><title>Error</title></head>");
            out.println("<body>");
            out.println("<h2>Database Error</h2>");
            out.println("<p>Error: " + e.getMessage() + "</p>");
            out.println("<a href='admin-portal.html'>Back to Admin Login</a>");
            out.println("</body>");
            out.println("</html>");
            e.printStackTrace();
        }
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.sendRedirect("admin-portal.html");
    }
}
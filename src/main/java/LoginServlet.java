import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    public LoginServlet() {
        super();
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // Get form parameters
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        LoginDAO loginDAO = new LoginDAO();
        
        try {
            // Validate student credentials
            StudentBean student = loginDAO.validateStudent(username, password);
            
            if (student != null) {
                // Student found - create session
                HttpSession session = request.getSession();
                session.setAttribute("userType", "student");
                session.setAttribute("userId", student.getRollNumber());
                session.setAttribute("name", student.getName());
                
                // Redirect to student page
                response.sendRedirect("student-dashboard.html");
                return;
            }
            
            // If we reach here, login failed
            out.println("<html>");
            out.println("<head><title>Login Failed</title></head>");
            out.println("<body>");
            out.println("<h2>Login Failed</h2>");
            out.println("<p>Invalid username or password.</p>");
            out.println("<a href='login.html'>Try Again</a>");
            out.println("</body>");
            out.println("</html>");
            
        } catch (Exception e) {
            out.println("<html>");
            out.println("<head><title>Error</title></head>");
            out.println("<body>");
            out.println("<h2>Database Error</h2>");
            out.println("<p>Error: " + e.getMessage() + "</p>");
            out.println("<a href='login.html'>Back to Login</a>");
            out.println("</body>");
            out.println("</html>");
            e.printStackTrace();
        }
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.sendRedirect("login.html");
    }
}
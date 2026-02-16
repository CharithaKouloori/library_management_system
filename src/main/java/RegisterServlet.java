import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    public RegisterServlet() {
        super();
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // Get form parameters
        String name = request.getParameter("fullname");
        String rollNumber = request.getParameter("username"); // Assuming username field is used for roll number
        String password = request.getParameter("password");
        
        // Create StudentBean object
        StudentBean student = new StudentBean();
        student.setName(name);
        student.setRollNumber(rollNumber);
        student.setPassword(password);
        
        RegisterDAO registerDAO = new RegisterDAO();
        
        try {
            // Register the student
            boolean success = registerDAO.registerStudent(student);
            
            if (success) {
                // Registration successful
                out.println("<html>");
                out.println("<head><title>Registration Successful</title></head>");
                out.println("<body>");
                out.println("<h2>Registration Successful</h2>");
                out.println("<p>Thank you for registering, " + name + "!</p>");
                out.println("<p>Your Roll Number is: " + rollNumber + "</p>");
                out.println("<p>You can now <a href='login.html'>login</a> to access the library.</p>");
                out.println("</body>");
                out.println("</html>");
            } else {
                // Registration failed
                out.println("<html>");
                out.println("<head><title>Registration Failed</title></head>");
                out.println("<body>");
                out.println("<h2>Registration Failed</h2>");
                out.println("<p>Sorry, we couldn't complete your registration.</p>");
                out.println("<a href='register.html'>Try Again</a>");
                out.println("</body>");
                out.println("</html>");
            }
            
        } catch (Exception e) {
            out.println("<html>");
            out.println("<head><title>Error</title></head>");
            out.println("<body>");
            out.println("<h2>Database Error</h2>");
            out.println("<p>Error: " + e.getMessage() + "</p>");
            out.println("<a href='register.html'>Back to Registration</a>");
            out.println("</body>");
            out.println("</html>");
            e.printStackTrace();
        }
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.sendRedirect("register.html");
    }
}
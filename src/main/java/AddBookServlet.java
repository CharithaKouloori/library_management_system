import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class AddBookServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    public AddBookServlet() {
        super();
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        try {
            // Get form parameters
            String title = request.getParameter("title");
            String author = request.getParameter("author");
            int availableCopies = Integer.parseInt(request.getParameter("available_copies"));
            
            // Create BookDAO and directly call the addBook method
            BookDAO bookDAO = new BookDAO();
            boolean success = bookDAO.addBook(title, author, availableCopies);
            
            out.println("<html>");
            out.println("<head><title>Add Book Result</title></head>");
            out.println("<body>");
            
            if (success) {
                out.println("<h3>Successfully added \"" + title + "\".</h3>");
            } else {
                out.println("<h3>Failed to add book.</h3>");
            }
            
            out.println("<p><a href='add-book.html'>Add another book</a></p>");
            out.println("<p><a href='admin-dashboard.html'>Back to dashboard</a></p>");
            out.println("</body>");
            out.println("</html>");
            
        } catch (Exception e) {
            out.println("<html>");
            out.println("<head><title>Error</title></head>");
            out.println("<body>");
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
            out.println("<p><a href='add-book.html'>Try again</a></p>");
            out.println("</body>");
            out.println("</html>");
            e.printStackTrace();
        }
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.sendRedirect("add-book.html");
    }
}
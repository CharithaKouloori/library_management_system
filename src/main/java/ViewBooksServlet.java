import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class ViewBooksServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    public ViewBooksServlet() {
        super();
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        try {
            // Use ViewBookDAO to get books from database
            ViewBookDAO viewBookDAO = new ViewBookDAO();
            List<ViewBookBean> books = viewBookDAO.getAllBooks();
            
            // Generate HTML for table rows
            StringBuilder tableRows = new StringBuilder();
            
            if (books != null && !books.isEmpty()) {
                for (ViewBookBean book : books) {
                    String status = book.getAvailableCopies() > 0 ? "Available" : "Unavailable";
                    String statusClass = book.getAvailableCopies() > 0 ? "status-available" : "status-unavailable";
                    
                    tableRows.append("<tr>");
                    tableRows.append("<td>").append(book.getTitle()).append("</td>");
                    tableRows.append("<td>").append(book.getAuthor()).append("</td>");
                    tableRows.append("<td>").append(book.getAvailableCopies()).append("</td>");
                    tableRows.append("<td class=\"").append(statusClass).append("\">").append(status).append("</td>");
                    tableRows.append("</tr>");
                }
            } else {
                tableRows.append("<tr><td colspan=\"4\" style=\"text-align: center; padding: 20px;\">")
                       .append("No books available at the moment.</td></tr>");
            }
            
            // Read the HTML template file
            java.io.BufferedReader reader = new java.io.BufferedReader(
                    new java.io.InputStreamReader(getServletContext().getResourceAsStream("/view-books.html")));
            String line;
            StringBuilder htmlContent = new StringBuilder();
            
            while ((line = reader.readLine()) != null) {
                htmlContent.append(line);
            }
            reader.close();
            
            // Replace the placeholder with actual book data
            String htmlOutput = htmlContent.toString().replace(
                    "<!-- Sample data - this will be replaced by data from the servlet -->", 
                    tableRows.toString());
            
            // Send the HTML response
            out.println(htmlOutput);
            
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<html><head><title>Error</title></head><body>");
            out.println("<h1>Error</h1>");
            out.println("<p>Sorry, there was an error loading the books. Please try again later.</p>");
            out.println("<p><a href='index.html'>Back to Home</a></p>");
            out.println("</body></html>");
        }
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}
/* File: AuthorsSummaryView2.java
 * AuthorDTO: Stanley Pieda
 * Date: 2015
 * Description: Demonstration of DAO Design Pattern with Servlet website
 */
package viewlayer;

import java.io.IOException;
import java.io.PrintWriter;

import businesslayer.AuthorsBusinessLogic;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import transferobjects.AuthorDTO;
import java.util.List;
import transferobjects.CredentialsDTO;

/**
 *
 * @author Stanley Pieda
 * @author George Kriger
 */
public class AuthorsSummaryView2 extends HttpServlet {
    private CredentialsDTO creds=new CredentialsDTO();
    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
//        try (PrintWriter out = response.getWriter()) {
        PrintWriter out = response.getWriter();
        try {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Authors Summary View</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Authors Summary View at " + request.getContextPath() + "</h1>");
          
            creds.setUsername(request.getParameter("username"));
            creds.setPassword(request.getParameter("password"));
            
            AuthorsBusinessLogic logic = new AuthorsBusinessLogic(creds);
            List<AuthorDTO> authors = logic.getAllAuthors();
            out.println("<table border=\"1\">");
            out.println("<tr>");
            out.println("<td>AuthorID</td>");
            out.println("<td>First Name</td>");
            out.println("<td>Last Name</td>");
            out.println("</tr>");
            for(AuthorDTO author : authors){
                out.printf("<tr><td>%d</td><td>%s</td><td>%s</td></tr>",
                    author.getAuthorID(), author.getFirstName(), author.getLastName());
            }
            out.println("</table>");
            out.println("</body>");
            out.println("</html>");
        } catch (SQLException ex) {
            out.println("<p>Error in DB</p>");
            
            out.println("</body>");
            out.println("</html>");
        } finally {
            out.close();
        }

    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package za.ump.scms.dict312.studentmanagementsystem;

import jakarta.inject.Inject;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author mbuya
 */

public class StudentTestServlet extends HttpServlet {
    //The CDI containe rwill automatically find the applicationScope bean
    //that implements the students service and inject it here
    
    @Inject
    private StudentService studentService;

    /**
     * This is a single serlet that is used to test our CDI setup
     * A Servlet is a basic way to handle web request in jarkarta EE.
     * We will cover servlet in more detail in a later class
     * @param request
     * @param response
     * @throws jakarta.servlet.ServletException
     * @throws java.io.IOException
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet StudentTestServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet StudentTestServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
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
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        out.println("<html><body>");
        out.println("<h1>Student Service CDI Injection Test</h1>");
        
        if(studentService == null){
            out.println("<p style = 'coloured;'>Injection Failed!</p>");
        }else{
            out.println("<p style = 'colour:green;'>Injection Successful!</p>");
            out.println("<h2>All Students:</h2>");
            out.println("<ul>");
            studentService.getAllStudents().forEach(student ->
                out.println("<li>" + student.toString() + "</li>")
            );
            out.println("</ul");
            out.println("<h2>Finding student with ID 2:</h2>");
            studentService.findStudentById(2L).ifPresentOrElse(
                student -> out.println("<p>" + student.toString() + "</p>"),
                () -> out.println("<p>Student not found</p>")
            );
        }
        out.println("</body></html>");
        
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

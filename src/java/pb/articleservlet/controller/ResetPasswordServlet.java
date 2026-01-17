/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package pb.articleservlet.controller;

import jakarta.ejb.EJB;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import pb.personblog.login.LoginEntity;
import pb.personblog.login.LoginEntityFacadeLocal;

/**
 *
 * @author dalph
 */
public class ResetPasswordServlet extends HttpServlet {

    @EJB
    private LoginEntityFacadeLocal lefl;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        
        String newPassword = request.getParameter("newPassword");
        String confirmedPassword = request.getParameter("confirmPassword");
        
        String email = (String) session.getAttribute("resetEmail");

        if (newPassword.equals(confirmedPassword) && email != null) {
            LoginEntity log = lefl.findByEmail(email); 
            if (log != null) {
                log.setPassword(newPassword);
                lefl.edit(log);

                session.removeAttribute("resetEmail");
                request.setAttribute("message", "Password successfully reset.");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            } else {
                request.setAttribute("errorMessage", "Something went wrong. Try again.");
                request.getRequestDispatcher("reset_password.jsp").forward(request, response);
            }
        } else {
            request.setAttribute("errorMessage", "Passwords do not match.");
            request.getRequestDispatcher("reset_password.jsp").forward(request, response);
        }
    }


}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package pb.articleservlet.controller;

import jakarta.ejb.EJB;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import pb.personblog.entity.PersonBlogEntity;
import pb.personblog.entity.PersonBlogEntityFacadeLocal;
import pb.personblog.login.LoginEntity;
import pb.personblog.login.LoginEntityFacadeLocal;

/**
 *
 * @author dalph
 */
public class LoginServlet extends HttpServlet {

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
        HttpSession session = request.getSession(true);
        
        String userName = request.getParameter("username");
        String passWord = request.getParameter("password");
        
        LoginEntity user = lefl.findByUsername(userName);

        if (user != null && user.getPassword().equals(passWord)) {
            session.setAttribute("user", user);
            session.setMaxInactiveInterval(30 * 60);
            
            response.sendRedirect("DashboardServlet.do");
        } else {
            request.setAttribute("errorMessage", "Invalid username or password.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }

    }


}

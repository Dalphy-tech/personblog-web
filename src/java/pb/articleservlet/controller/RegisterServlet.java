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
import java.util.List;
import pb.personblog.entity.PersonBlogEntity;
import pb.personblog.entity.PersonBlogEntityFacadeLocal;
import pb.personblog.login.LoginEntity;
import pb.personblog.login.LoginEntityFacadeLocal;

/**
 *
 * @author dalph
 */
public class RegisterServlet extends HttpServlet {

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
        String userName = request.getParameter("username");
        String passWord = request.getParameter("password");
        String email = request.getParameter("email");
        
        LoginEntity user = new LoginEntity();
        user.setUsername(userName);
        user.setPassword(passWord);
        user.setEmail(email);
        
        lefl.create(user);
        
        request.setAttribute("message", "Registered Successfully");
        request.getRequestDispatcher("register.jsp").forward(request, response);
    
    }

}

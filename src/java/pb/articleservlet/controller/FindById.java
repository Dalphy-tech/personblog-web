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
import pb.personblog.entity.PersonBlogEntity;
import pb.personblog.entity.PersonBlogEntityFacadeLocal;

/**
 *
 * @author dalph
 */
public class FindById extends HttpServlet {

    @EJB
    private PersonBlogEntityFacadeLocal pbefl;
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idParam = request.getParameter("id");

        if(idParam != null){
            int id = Integer.parseInt(idParam);

            // Get EJB
            PersonBlogEntity article = pbefl.find(id); 
            request.setAttribute("article", article);
            
            RequestDispatcher dis = request.getRequestDispatcher("viewArticle.jsp");
            dis.forward(request, response);
        }
    }

}

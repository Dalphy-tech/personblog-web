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
public class AllServlet extends HttpServlet {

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
        String action = request.getParameter("action");
        
        if("delete".equals(action)){
            int id = Integer.parseInt(request.getParameter("id"));
            
            PersonBlogEntity pbe = pbefl.find(id);
            
            pbefl.remove(pbe);
            
            response.sendRedirect("DashboardServlet.do");
            
        }else if("edit".equals(action)){
             int id = Integer.parseInt(request.getParameter("id"));
             
             PersonBlogEntity pbe = pbefl.find(id);
             
             request.setAttribute("pbe", pbe);
             
             RequestDispatcher dis = request.getRequestDispatcher("edit_article.jsp");
             dis.forward(request, response);
        }
    }

}

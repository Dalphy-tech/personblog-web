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
import java.util.Date;
import pb.personblog.entity.PersonBlogEntity;
import pb.personblog.entity.PersonBlogEntityFacadeLocal;

/**
 *
 * @author dalph
 */
public class ArticleServlet extends HttpServlet {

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
        String articleTitle;
        Date publishedDate;
        String content;
        int articleId;
        String selectedButton = request.getParameter("param");
        String action = request.getParameter("action");
        
        if("Publish".equals(selectedButton)){
            //articleId = Integer.parseInt(request.getParameter("id"));
            articleTitle = request.getParameter("title");
            publishedDate = new Date();
            content = request.getParameter("content");
            
            PersonBlogEntity pbe = new PersonBlogEntity();
            pbe.setTitles(articleTitle);
            pbe.setPublisheddate(publishedDate);
            pbe.setContents(content);
            
            pbefl.create(pbe);
            
            String message = "Added susccefully";
            request.setAttribute("message", message);
            
            RequestDispatcher dis = request.getRequestDispatcher("new_article.jsp");
            dis.forward(request, response);
            
        }else if("update".equals(action)){
            articleId = Integer.parseInt(request.getParameter("id"));
            String newArticleTitle = request.getParameter("title");
            Date newPublishedDate = new Date();
            String newContent = request.getParameter("content");
            
            PersonBlogEntity pbe = pbefl.find(articleId);
            pbe.setTitles(newArticleTitle);
            pbe.setPublisheddate(newPublishedDate);
            pbe.setContents(newContent);
            
            pbefl.edit(pbe);
            
            //String message = "Updated susccefully";
            //request.setAttribute("message", message);
            
            response.sendRedirect("DashboardServlet.do");
            
        }
    }

}

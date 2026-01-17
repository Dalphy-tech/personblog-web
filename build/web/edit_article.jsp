<%-- 
    Document   : edit_article
    Created on : 17 Jan 2026, 08:28:09
    Author     : dalph
--%>

<%@page import="pb.personblog.entity.PersonBlogEntity"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>PersonBlog Website</title>
        <style>
            body {
                margin: 0;
                padding: 0;
                background: linear-gradient(to right, #0f2027, #203a43, #2c5364);
                font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                display: flex;
                justify-content: center;
                align-items: center;
                height: 100vh;
                color: white;
            }

            .article-container {
                background-color: rgba(0, 0, 0, 0.7);
                padding: 40px;
                border-radius: 15px;
                box-shadow: 0 0 15px rgba(64, 224, 208, 0.5);
                width: 350px;
            }

            .article-container h2 {
                text-align: center;
                margin-bottom: 25px;
                color: #40E0D0;
            }

            label {
                display: block;
                margin-bottom: 5px;
                font-weight: bold;
            }

            .article-container input[type="text"],
            .article-container input[type="number"]{
                width: 100%;
                padding: 10px;
                margin-bottom: 20px;
                border: none;
                border-radius: 8px;
                background-color: #e0f7f5;
                color: #333;
            }

            .article-container input[type="submit"] {
                width: 100%;
                padding: 12px;
                background-color: #40E0D0;
                color: black;
                border: none;
                border-radius: 8px;
                font-size: 16px;
                cursor: pointer;
                transition: background 0.3s ease;
            }

            .article-container input[type="submit"]:hover {
                background-color: #2fccc2;
            }

            .article-container p {
                text-align: center;
                margin-top: 10px;
            }

            .article-container a {
                color: #40E0D0;
                text-decoration: none;
            }

            .article-container a:hover {
                text-decoration: underline;
            }
             
        </style>
        
    </head>
    <body>
        
         <form class="article-container" action="ArticleServlet.do" method="POST">
             <%
                String message = (String)request.getAttribute("message");

                if(message != null){
                %>
                <p><%=message%></p>
                <%
                }
            %>
            
            <h1>Update Article</h1>
            
            <%
                PersonBlogEntity pbe = (PersonBlogEntity) request.getAttribute("pbe");
            %>
            
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="id" value="<%=pbe.getId()%>">
             
            <label>Article Title</label>
            <input type="text" name="title" value="<%=pbe.getTitles()%>" required><br>
            
            <label>Content</label>
            <textarea name="content" required><%=pbe.getContents()%></textarea><br>
            
            <label></label>
            <input type="submit" value="Update Article" name="param" /><br>
            
            <p>Go back to <a href="DashboardServlet.do">dashboard</a></p>
        </form>
        
    </body>
</html>

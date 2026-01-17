<%-- 
    Document   : viewArticle
    Created on : 17 Jan 2026, 14:03:45
    Author     : dalph
--%>

<%@page import="java.util.List"%>
<%@page import="pb.personblog.entity.PersonBlogEntity"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>PersonBlog</title>
    <style>
            * {
                margin: 0;
                padding: 0;
                box-sizing: border-box;
            }

            body {
                font-family: 'Arial', sans-serif;
                color: #fff;
                background-color: #000000;
                height: 100vh;
                overflow: hidden;
            }

            .navbar {
                display: flex;
                justify-content: space-between;
                align-items: center;
                padding: 20px 50px;
                background-color: #111;
                border-bottom: 2px solid #1ABC9C;
            }

            .logo {
                font-size: 28px;
                font-weight: bold;
                color: #1ABC9C;
            }

            .nav-links {
                list-style: none;
                display: flex;
                gap: 30px;
            }

            .nav-links a {
                color: white;
                text-decoration: none;
                font-weight: 500;
                transition: color 0.3s;
            }

            .nav-links a:hover {
                color: #1ABC9C;
            }

            .login-btn {
                padding: 10px 20px;
                background: #1ABC9C;
                border-radius: 30px;
                color: black;
                text-decoration: none;
                font-weight: bold;
                transition: transform 0.3s;
            }

            .login-btn:hover {
                transform: scale(1.05);
                background-color: #16a085;
            }

            .hero {
                display: flex;
                align-items: first;
                justify-content: center;
                text-align: center;
                height: calc(100vh - 80px);
                padding: 20px;
                background: linear-gradient(to bottom, #000000, #0a0a0a);
                position: relative;
                min-height: 100vh;
                overflow-y: auto;
            }

            .hero-content {
                max-width: 800px;
                z-index: 1;
            }

            .hero-content h1 {
                font-size: 3rem;
                font-family: 'Impact', sans-serif;
                color: #1ABC9C;
                margin-bottom: 20px;
            }

            .hero-content p {
                font-size: 1.2rem;
                margin-bottom: 30px;
                color: #ccc;
            }

            .play-btn {
                padding: 15px 30px;
                background: #1ABC9C;
                border-radius: 30px;
                color: black;
                text-decoration: none;
                font-weight: bold;
                font-size: 1rem;
                transition: transform 0.3s;
            }

            .play-btn:hover {
                transform: scale(1.1);
                background-color: #16a085;
            }
        </style>
        
</head>
<body>


    <header class="navbar">
            <div class="logo">PERSONBLOG</div>
            
            <a href="index.jsp" class="login-btn">Home</a>
            <a href="login.jsp" class="login-btn">Blog</a>
            <a href="#" class="login-btn">Contact</a>
    </header>
   
    <!-- RECENT ARTICLES -->
    <section class="hero">
        

        <form action="HomeViewServlet.do" method="POST">
            <div class="hero-content">
                
                <%
                    PersonBlogEntity p = (PersonBlogEntity)request.getAttribute("article");

                    if(p != null){
                        %>
                        <h2>Article / <%=p.getId()%></h2>
                            <div class="play-btn">
                                <h3><%=p.getTitles()%></h3>
                                <p class="date"><%=p.getPublisheddate()%></p>

                                <p class="preview">
                                    <%=p.getContents()%>
                                </p>
                            </div>
                        <%
                        
                    }
                %>
            </div>
        </form>
        
    </section>

</body>
</html>

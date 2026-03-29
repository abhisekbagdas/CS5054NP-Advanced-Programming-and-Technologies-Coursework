package com.powerrengers.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.*;
import java.nio.file.*;

@WebServlet({"/about", "/contact"})
public class StaticPageServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getServletPath();
        String fileName = path.substring(1) + ".html";
        String filePath = getServletContext().getRealPath("/static/pages/" + fileName);

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            String content = new String(Files.readAllBytes(Paths.get(filePath)));

            String contextPath = request.getContextPath();
            content = content.replace("../css/", contextPath + "static/css/staticCSS/mainStaticPage.css");

            out.println(content);
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.println("<h1>Page Not Found</h1>");
        }

        out.close();
    }
}
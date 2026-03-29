package com.powerrengers.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet ("/findMistri")
public class FindmistriServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException{
        //Code Here
        String action = request.getParameter("action");

        if (action == null) {
            request.getRequestDispatcher("/WEB-INF/views/findMistri.jsp")
                    .forward(request, response);
        }
    }
}

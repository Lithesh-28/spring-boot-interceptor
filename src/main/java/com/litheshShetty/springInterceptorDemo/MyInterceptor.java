package com.litheshShetty.springInterceptorDemo;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;

public class MyInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        System.out.println("This is pre handler");

        String name = request.getParameter("user");
        if (name!=null && name.startsWith("l")){
            response.setContentType("text/html");
            response.getWriter().println("<h1>Invalid name.. Name Should not Start with l</h1>");
            return false;
        }
        return true;
    }
}

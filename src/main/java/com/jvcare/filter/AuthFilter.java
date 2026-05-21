package com.jvcare.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;
import java.io.IOException;

@WebFilter(urlPatterns = {"/admin/*", "/doctor/*", "/patient/*"})
public class AuthFilter implements Filter {
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpSession session = httpRequest.getSession(false);
        
        String loginURI = httpRequest.getContextPath() + "/login";
        
        // Kiểm tra xem người dùng đã đăng nhập (session có chứa "user") chưa
        boolean isLoggedIn = (session != null && session.getAttribute("user") != null);
        boolean isLoginRequest = httpRequest.getRequestURI().equals(loginURI);
        
        // Cho phép đi tiếp nếu đã đăng nhập hoặc đang ở trang login
        if (isLoggedIn || isLoginRequest) {
            chain.doFilter(request, response);
        } else {
            // Nếu chưa đăng nhập, đá đít về trang login ngay lập tức
            httpResponse.sendRedirect(loginURI);
        }
    }
    
    @Override
    public void destroy() {}
}
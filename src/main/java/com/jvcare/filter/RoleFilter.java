package com.jvcare.filter;

import com.jvcare.model.User;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;
import java.io.IOException;

@WebFilter(urlPatterns = {"/admin/*", "/doctor/*", "/patient/*"})
public class RoleFilter implements Filter {
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpSession session = httpRequest.getSession(false);
        
        if (session != null && session.getAttribute("user") != null) {
            // Giả định bạn có class User chứa thuộc tính getRole()
            // Ép kiểu object trong session thành đối tượng User thực tế của bạn
            Object userObj = session.getAttribute("user");
            String role = "";
            
            try {
                // Thử gọi hàm lấy quyền bằng kỹ thuật Reflection (tránh lỗi đỏ nếu chưa rõ kiểu dữ liệu gốc)
                role = userObj.getClass().getMethod("getRole").invoke(userObj).toString();
            } catch (Exception e) {
                // Cách dự phòng: nếu phân quyền dạng chuỗi đơn giản
                role = String.valueOf(userObj); 
            }
            
            String requestURI = httpRequest.getRequestURI();
            boolean hasAccess = false;
            
            // Kiểm tra phân quyền tương ứng đường dẫn
            if (requestURI.contains("/admin/") && "ADMIN".equalsIgnoreCase(role)) {
                hasAccess = true;
            } else if (requestURI.contains("/doctor/") && "DOCTOR".equalsIgnoreCase(role)) {
                hasAccess = true;
            } else if (requestURI.contains("/patient/") && "PATIENT".equalsIgnoreCase(role)) {
                hasAccess = true;
            }
            
            if (hasAccess) {
                chain.doFilter(request, response); // Hợp lệ thì cho đi tiếp
            } else {
                // Không đúng quyền, báo lỗi 403 (Bị từ chối truy cập)
                httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN);
            }
        } else {
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login");
        }
    }
    
    @Override
    public void destroy() {}
}
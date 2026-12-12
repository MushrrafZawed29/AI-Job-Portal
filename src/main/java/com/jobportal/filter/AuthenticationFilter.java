
package com.jobportal.filter;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter(urlPatterns = {
    "/candidate-dashboard.html",
    "/recruiter-dashboard.html"
})
public class AuthenticationFilter implements Filter {

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("userEmail") == null) {

            res.sendRedirect(req.getContextPath() + "/login.html");
            return;
        }

        String role = (String) session.getAttribute("userRole");
        String requestURI = req.getRequestURI();

        if (requestURI.endsWith("candidate-dashboard.html")
                && !"CANDIDATE".equals(role)) {

            res.sendError(HttpServletResponse.SC_FORBIDDEN,
                    "Access denied.");
            return;
        }

        if (requestURI.endsWith("recruiter-dashboard.html")
                && !"RECRUITER".equals(role)) {

            res.sendError(HttpServletResponse.SC_FORBIDDEN,
                    "Access denied.");
            return;
        }

        chain.doFilter(request, response);
    }
}

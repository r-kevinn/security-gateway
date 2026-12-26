package com.kevin.security_gateway;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

@Component
public class ApiKeyFilter extends OncePerRequestFilter {

    private static final String VALID_API_KEY = "my-secret-key";

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getRequestURI();

        // 1. Leave /health open
        if (path.equals("/health")) {
            filterChain.doFilter(request, response);
            return;
        }

        // 2. Block if header is missing or wrong
        String apiKey = request.getHeader("X-API-KEY");
        if (!VALID_API_KEY.equals(apiKey)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); // 401
            response.getWriter().write("Blocked: Invalid X-API-KEY");
            return;
        }

        // 3. Valid key -> pass to Controller
        filterChain.doFilter(request, response);
    }
}
package com.affordmed.urlshortener.middleware;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.time.Instant;

public class LoggingFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        if (request instanceof HttpServletRequest) {
            HttpServletRequest httpRequest = (HttpServletRequest) request;
            String method = httpRequest.getMethod();
            String uri = httpRequest.getRequestURI();
            String timestamp = Instant.now().toString();

            System.err.println("[" + timestamp + "] " + method + " " + uri);
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {}
}

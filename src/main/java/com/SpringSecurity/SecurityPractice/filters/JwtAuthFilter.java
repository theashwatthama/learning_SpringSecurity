package com.SpringSecurity.SecurityPractice.filters;

import com.SpringSecurity.SecurityPractice.entities.User;
import com.SpringSecurity.SecurityPractice.services.JwtService;
import com.SpringSecurity.SecurityPractice.services.SessionService;
import com.SpringSecurity.SecurityPractice.services.UserService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;

@Component
@RequiredArgsConstructor
@Slf4j
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserService userService;
    private final SessionService sessionService;

    @Autowired
    @Qualifier("handlerExceptionResolver")
    private HandlerExceptionResolver handlerExceptionResolver;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        try {
            log.info("JWT filter started for request: {}", request.getRequestURI());

            final String requestTokenHandler = request.getHeader("Authorization");
            if (requestTokenHandler == null || !requestTokenHandler.startsWith("Bearer")) {

                log.debug("No Bearer token found. Skipping JWT Authentication");

                filterChain.doFilter(request, response);
                return;

            }

            String token = requestTokenHandler.substring(7).trim();

            log.debug("Bearer token extracted from request");

            Long userId = jwtService.getUserIdFromToken(token);
            log.info("User id extracted from JWT: {}", userId);

            if(userId == null ){
                SecurityContextHolder.clearContext();

                response.sendError(HttpServletResponse.SC_UNAUTHORIZED,"Invalid or expired session");
                return;
            }

            if (SecurityContextHolder.getContext().getAuthentication() == null) {
                User user = userService.getUserById(userId);
                log.info("User fetched successfully for id: {}", user.getId());
                UsernamePasswordAuthenticationToken authenticationToken =
                        new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                authenticationToken.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                log.info("Authentication successful for user Name: {}", user.getName());
            }

            filterChain.doFilter(request, response);

        } catch (Exception e) {
            log.error("Exception occurred while processing JWT request", e);
            handlerExceptionResolver.resolveException(request, response, null, e);
        }
    }
}

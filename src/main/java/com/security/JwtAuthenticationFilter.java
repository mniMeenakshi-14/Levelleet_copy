package com.levelleet.levelleet_backend.security;

import com.levelleet.levelleet_backend.entity.User;
import com.levelleet.levelleet_backend.repository.UserRepository;
import com.levelleet.levelleet_backend.service.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserRepository userRepository;

    public JwtAuthenticationFilter(
            JwtService jwtService,
            UserRepository userRepository) {

        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        // TEMPORARY DEBUGGING
        System.out.println("========== JWT DEBUG START ==========");
        System.out.println("REQUEST METHOD: " + request.getMethod());
        System.out.println("REQUEST URI: " + request.getRequestURI());
        System.out.println("AUTH HEADER PRESENT: " + (authHeader != null));
        System.out.println("BEARER TOKEN PRESENT: "
                + (authHeader != null && authHeader.startsWith("Bearer ")));

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {

            System.out.println("JWT STATUS: Authorization header missing or invalid");

            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);

        try {

            String email = jwtService.extractEmail(token);

            System.out.println("JWT EMAIL EXTRACTED: " + (email != null));

            if (email != null
                    && SecurityContextHolder.getContext().getAuthentication() == null) {

                User user = userRepository.findByEmail(email).orElse(null);

                System.out.println("USER FOUND: " + (user != null));

                if (user != null
                        && Boolean.TRUE.equals(user.getIsActive())
                        && jwtService.isTokenValid(token, email)) {

                    UsernamePasswordAuthenticationToken authentication
                            = new UsernamePasswordAuthenticationToken(
                                    email,
                                    null,
                                    List.of(new SimpleGrantedAuthority("ROLE_USER"))
                            );

                    SecurityContextHolder.getContext()
                            .setAuthentication(authentication);

                    System.out.println("JWT AUTHENTICATION: SUCCESS");

                } else {

                    System.out.println("JWT AUTHENTICATION: FAILED");
                    System.out.println("USER ACTIVE: "
                            + (user != null && Boolean.TRUE.equals(user.getIsActive())));
                }
            }

        } catch (Exception e) {

            System.out.println("JWT ERROR: " + e.getClass().getSimpleName());
            System.out.println("JWT ERROR MESSAGE: " + e.getMessage());

            SecurityContextHolder.clearContext();
        }

        System.out.println("========== JWT DEBUG END ==========");

        filterChain.doFilter(request, response);
    }
}

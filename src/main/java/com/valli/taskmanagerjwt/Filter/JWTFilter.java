package com.valli.taskmanagerjwt.Filter;

import com.valli.taskmanagerjwt.Service.JWTService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;

@Component
public class JWTFilter extends OncePerRequestFilter {

    @Autowired
    JWTService jwtser;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        String authHeader =
                request.getHeader("Authorization");

        if(authHeader != null &&
                authHeader.startsWith("Bearer "))
        {

            String token =
                    authHeader.substring(7);

            boolean valid =
                    jwtser.validateToken(token);

            if(valid)
            {
                String email =
                        jwtser.extractEmail(token);

               /// System.out.println(email);

                UsernamePasswordAuthenticationToken authtoken=new UsernamePasswordAuthenticationToken(email,null,new ArrayList<>());

                SecurityContextHolder.getContext().setAuthentication(authtoken);

                System.out.println("User Authenticated");
            }
            else
            {
                System.out.println("Invalid Token");
            }
        }

        filterChain.doFilter(request,response);
    }
}
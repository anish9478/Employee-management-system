package com.example.employee_management_system.security;

import com.example.employee_management_system.entity.UserEntity;
import com.example.employee_management_system.repository.UserRepository;
import com.example.employee_management_system.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    @Autowired
    private JwtService jwtService;
    @Autowired
    private UserRepository userRepository;



    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {
        String authheader = request.getHeader("Authorization");
        if(authheader == null || !authheader.startsWith("Bearer ")) {
            filterChain.doFilter(request,response);
            return;
        }

        String token = authheader.substring(7);
        String email = jwtService.extractEmail(token);


        if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserEntity user =  userRepository.findByEmail(email).orElseThrow();
            List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_"+user.getRole()));
            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                    user,
                    null,
                    authorities
            );
            System.out.println(user.getEmail());
            System.out.println(user.getRole());
            System.out.println(authorities);
                SecurityContextHolder.getContext().setAuthentication(authentication);

        }
        filterChain.doFilter(request, response);
    }
}

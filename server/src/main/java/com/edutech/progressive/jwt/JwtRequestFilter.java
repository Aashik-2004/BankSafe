package com.edutech.progressive.jwt;
 
import java.io.IOException;
 
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
 
import io.jsonwebtoken.JwtException;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
 
@Component
public class JwtRequestFilter extends OncePerRequestFilter {
 
    private final UserDetailsService userDetailsService;
 
    private final JwtUtil jwtUtil;
 
    @Autowired
    public JwtRequestFilter(
            UserDetailsService userDetailsService,
            JwtUtil jwtUtil) {
 
        this.userDetailsService = userDetailsService;
        this.jwtUtil = jwtUtil;
    }
 
    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {
 
        String authorizationHeader =
                request.getHeader("Authorization");
 
        if (authorizationHeader != null
                && authorizationHeader.startsWith("Bearer ")) {
 
            String token = authorizationHeader.substring(7);
 
            try {
 
                String username =
                        jwtUtil.extractUsername(token);
 
                if (username != null
                        && SecurityContextHolder.getContext()
                                .getAuthentication() == null) {
 
                    UserDetails userDetails =
                            userDetailsService
                                    .loadUserByUsername(username);
 
                    if (jwtUtil.validateToken(token, userDetails)
                            && userDetails.isEnabled()
                            && userDetails.isAccountNonLocked()
                            && userDetails.isAccountNonExpired()
                            && userDetails.isCredentialsNonExpired()) {
 
                        UsernamePasswordAuthenticationToken
                                authenticationToken =
                                new UsernamePasswordAuthenticationToken(
                                        userDetails,
                                        null,
                                        userDetails.getAuthorities());
 
                        authenticationToken.setDetails(
                                new WebAuthenticationDetailsSource()
                                        .buildDetails(request));
 
                        SecurityContextHolder.getContext()
                                .setAuthentication(authenticationToken);
                    }
                }
 
            } catch (JwtException |
                     IllegalArgumentException |
                     AuthenticationException e) {
 
                SecurityContextHolder.clearContext();
            }
        }
 
        filterChain.doFilter(request, response);
    }
}
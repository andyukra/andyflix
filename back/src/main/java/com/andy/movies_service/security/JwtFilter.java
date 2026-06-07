package com.andy.movies_service.security;

import com.andy.movies_service.entity.UserPrincipal;
import com.andy.movies_service.util.JwtUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
//import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtils jwtUtils;
    private final UserDetailsService userDetailsService;
    //private final HandlerExceptionResolver resolver;

    @Override
    @NullMarked
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        //VALID IF USER IS AUTHENTICATED
        if(SecurityContextHolder.getContext().getAuthentication() != null) {
            filterChain.doFilter(request, response);
            return;
        }
        String authorization = request.getHeader("Authorization");
        //VALIDATE IF EXISTS AUTH HEADER WITH BEARER
        if(authorization == null || !authorization.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }
        //EXTRACT TOKEN, USERNAME, SEARCH ON DB, VALIDATE
        String token = authorization.substring(7);
        Map<String, Object> claims = jwtUtils.extractClaims(token);
        String username = claims.get("username").toString();
        if(username.isBlank()) {
            filterChain.doFilter(request, response);
            return;
        }
        UserDetails user;
        try {
            user = userDetailsService.loadUserByUsername(username);
        } catch(Exception ex) {
            //resolver.resolveException(request, response, null, ex);
            filterChain.doFilter(request, response);
            return;
        }
        if(jwtUtils.isTokenExpired(token)) {
            filterChain.doFilter(request, response);
            return;
        }
        //CREATE AUTH OBJECT AND SAVE ON SECURITY CONTEXT
        UserPrincipal userDetails = new UserPrincipal(
                (long) claims.get("id"),
                user.getUsername(),
                user.getAuthorities()
        );
        UsernamePasswordAuthenticationToken authUser = new UsernamePasswordAuthenticationToken(
                userDetails,
                null,
                user.getAuthorities()
        );
        SecurityContextHolder.getContext().setAuthentication(authUser);
        //NEXT FILTER
        filterChain.doFilter(request, response);
    }
}

package com.example.HelloWorld;

import java.io.IOException;
import java.util.List;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.HelloWorld.utils.JwtUtil;

@Component
public class JwtFilter extends OncePerRequestFilter {
	@Autowired
	private JwtUtil jwtUtil;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String authHeader = request.getHeader("Athorization");
		if(authHeader!=null && authHeader.startsWith("Bearer")) {
			String token=authHeader.substring(7);
			if(jwtUtil.validateJwtToken(token)) {
				String email=jwtUtil.extractEmail(token);
				var auth = new UsernamePasswordAuthenticationToken(email,null,List.of());
				SecurityContextHolder.getContext().setAuthentication(auth);
				
			}
			
		}
		filterChain.doFilter(request,response);
		
		
	}

}

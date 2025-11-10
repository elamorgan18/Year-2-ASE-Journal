package uk.ac.cf.spring.ase_journal_project.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;

import java.io.IOException;

public class CustomAuthenticationFailureHandler implements AuthenticationFailureHandler {

    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception)
            throws IOException {

        // You could log attempts here for audit purposes
        System.out.println("Authentication Failure Handler invoked: " + exception.getMessage());
        System.out.println("Request URI: " + request.getRequestURI());

        // Redirect back to login with an error flag for your frontend to show "Invalid credentials"
        response.sendRedirect("/login?error");
    }
}

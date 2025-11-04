package uk.ac.cf.spring.ase_journal_project.security;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;

import java.io.IOException;

public class CustomAuthenticationSuccessHandler extends SavedRequestAwareAuthenticationSuccessHandler {

    // This class can be used to handle successful authentication events.
    // For example, you could log the event or redirect the user to a specific page.

    // Implement the method from AuthenticationSuccessHandler if needed.
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        // Handle successful authentication

        System.out.println("Authentication Success Handler invoked: " + authentication.getName());
        super.onAuthenticationSuccess(request, response, authentication);


    }
}

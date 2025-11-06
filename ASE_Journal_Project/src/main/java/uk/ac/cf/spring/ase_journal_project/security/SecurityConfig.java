package uk.ac.cf.spring.ase_journal_project.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.jdbc.JdbcDaoImpl;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.logout.LogoutHandler;

import javax.sql.DataSource;

/**
 * Spring Security Configuration using JDBC Authentication (JdbcDaoImpl).
 *
 * This configuration relies on the 'users' table and the 'user_authorities' view
 * defined in my schema.sql
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final DataSource dataSource;

    public SecurityConfig(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    private static final String[] ENDPOINTS_WHITELIST = {
            "/images/**",
            "/scripts/**",
            "/styles/**",
            "/login/**"


    };

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                // 1. Configure Request Authorization (Who can access what)
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/create-user").permitAll()
                        .requestMatchers("/list-users").permitAll()
                        .requestMatchers("/disable-user").permitAll()
                        .requestMatchers("/enable-user").permitAll()
                        // Allow static resources, home, and login page to be accessed by anyone
                        .requestMatchers(ENDPOINTS_WHITELIST).permitAll()
                        // All other requests only require successful login (authentication)
                        .anyRequest().authenticated()
                )
                // 2. Configure Form-Based Login
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        // Redirects successfully logged-in users to /journal
                        .defaultSuccessUrl("/journal", true)
                )
                // 3. Configure Logout
                .logout(logout -> logout
                        .logoutUrl("/logout")       // Default URL to trigger logout
                        .logoutSuccessUrl("/login?logout") // Redirect after successful logout
                        .permitAll()
                )
                // 4. Disable CSRF for simplified testing
                .csrf(AbstractHttpConfigurer::disable);

        return http.build();
    }

//    private LogoutHandler logoutHandler() {
//        return new CustomLogoutHandler();
//    }
//
//    private AccessDeniedHandler accessDeniedHandler() {
//        return new CustomAccessDeniedHandler();
//    }
//
//
//    private AuthenticationSuccessHandler authenticationSuccessHandler() {
//        return new CustomAuthenticationSuccessHandler();
//    }
//
//    private AuthenticationFailureHandler authenticationFailureHandler() {
//        return new CustomAuthenticationFailureHandler();
//    }


    @Bean
    public UserDetailsService userDetailsService() {
        // Initialise JdbcDaoImpl and give it access to the DataSource.
        JdbcDaoImpl userDetailsDao = new JdbcDaoImpl();
        userDetailsDao.setDataSource(dataSource);


        userDetailsDao.setUsersByUsernameQuery(
                "SELECT username, password, enabled FROM users WHERE username = ?"
        );


        userDetailsDao.setAuthoritiesByUsernameQuery(
                "SELECT username, authority FROM user_authorities WHERE username = ?"
        );

        return userDetailsDao;
    }

}
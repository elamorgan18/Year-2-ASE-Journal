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
            "/login/**",
            "/create-user"


    };

//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//
//        http
//                .authorizeHttpRequests(authorize -> authorize
//                        .requestMatchers(ENDPOINTS_WHITELIST).permitAll()
//                        .requestMatchers("/list-users", "/disable-user", "/enable-user").hasAuthority("ROLE_ADMIN")
//                        .anyRequest().authenticated()
//                )
//                .formLogin(form -> form
//                        .loginPage("/login")
//                        .loginProcessingUrl("/login")
//                        .failureHandler((request, response, exception) -> {
//                            // 👇 Detects when a user is disabled
//                            if (exception instanceof org.springframework.security.authentication.DisabledException) {
//                                response.sendRedirect("/login?disabled");
//                            } else {
//                                response.sendRedirect("/login?error");
//                            }
//                        })
//                        .defaultSuccessUrl("/journal", true)
//                        .permitAll()
//                )
//                .logout(logout -> logout
//                        .logoutUrl("/logout")
//                        .logoutSuccessUrl("/login?logout")
//                        .permitAll()
//                )
//                .csrf(AbstractHttpConfigurer::disable);
//
//        return http.build();
//    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers(ENDPOINTS_WHITELIST).permitAll()
                        .requestMatchers("/list-users", "/disable-user", "/enable-user", "/admin/**")
                        .hasAuthority("ROLE_ADMIN")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .successHandler((request, response, authentication) -> {
                            var authorities = authentication.getAuthorities();
                            boolean isAdmin = authorities.stream()
                                    .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"));

                            if (isAdmin) {
                                response.sendRedirect("/admin/home");
                            } else {
                                response.sendRedirect("/journal");
                            }
                        })
                        .failureHandler((request, response, exception) -> {
                            if (exception instanceof org.springframework.security.authentication.DisabledException) {
                                response.sendRedirect("/login?disabled");
                            } else {
                                response.sendRedirect("/login?error");
                            }
                        })
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                )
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
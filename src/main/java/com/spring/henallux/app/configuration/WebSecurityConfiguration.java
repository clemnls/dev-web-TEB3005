package com.spring.henallux.app.configuration;

import org.apache.tomcat.util.http.Rfc6265CookieProcessor;
import org.springframework.boot.tomcat.servlet.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class WebSecurityConfiguration {
    public static final String ROOT_URL = "/";
    public static final String LOGIN_PAGE_URL = "/login";
    public static final String REGISTER_PAGE_URL = "/register";
    public static final String LOGOUT_URL = "/logout";
    public static final String[] PUBLIC_URLS = {
            "/css/**",
            "/script/**",
            "/images/**",
            ROOT_URL,
            "/about",
            "/catalog",
            "/catalog/**",
            "/gear",
            "/gear/**",
            "/models/**",
            "/accessories/**",
            "/cart",
            "/cart/**",
            REGISTER_PAGE_URL,
            LOGIN_PAGE_URL,
            "/order/*/success",
            "/order/*/cancelled",
            "/error",
            "/error/**"
    };
    public static final String[] ADMIN_URLS = {};
    public static final String[] AUTHENTICATED_USER_URLS = {
            "/account/**",
            "/order/**",
            "/orders"
    };

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(PUBLIC_URLS).permitAll()
                        .requestMatchers(AUTHENTICATED_USER_URLS).authenticated()
                        .anyRequest().denyAll()
                )
                .formLogin(form -> form
                        .loginPage(LOGIN_PAGE_URL)
                        .defaultSuccessUrl(ROOT_URL, false)
                        .failureUrl(LOGIN_PAGE_URL + "?error=true")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl(LOGOUT_URL)
                        .logoutSuccessUrl(ROOT_URL)
                        .deleteCookies("JSESSIONID")
                )
                .headers(
                        headers -> headers.contentSecurityPolicy(
                                csp ->
                                        csp.policyDirectives(
                                                "script-src 'self';"
                                        )
                        )
                );
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8();
    }

    @Bean
    public WebServerFactoryCustomizer<TomcatServletWebServerFactory> cookieProcessorCustomizer() {
        return factory -> factory.addContextCustomizers(context -> {
            Rfc6265CookieProcessor cookieProcessor = new Rfc6265CookieProcessor();
            cookieProcessor.setSameSiteCookies("Strict");
            context.setCookieProcessor(cookieProcessor);
        });
    }
}

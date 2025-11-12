package de.htw.wahlomat.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.*;

import java.util.List;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Für SPA/REST: kein CSRF-Token
                .csrf(csrf -> csrf.disable())

                // Wichtig: Security soll CORS anhand der Bean unten abwickeln
                .cors(Customizer.withDefaults())

                // Pfade freigeben/absichern
                .authorizeHttpRequests(auth -> auth
                        // 👉 Eure API für’s Frontend (bis Auth fertig ist) freigeben
                        .requestMatchers("/api/**").permitAll()

                        // 👉 Swagger/OpenAPI zugänglich lassen (du hast springdoc drin)
                        .requestMatchers(
                                "/v3/api-docs/**",
                                "/swagger-ui.html",
                                "/swagger-ui/**"
                        ).permitAll()

                        // Preflight-Requests immer erlauben
                        .requestMatchers(org.springframework.http.HttpMethod.OPTIONS, "/**").permitAll()

                        // Rest aktuell offen – später anziehen
                        .anyRequest().permitAll()
                );

        return http.build();
    }

    @Bean
    CorsConfigurationSource corsConfigurationSource() {
        var cfg = new CorsConfiguration();

        // ❗ Mit Credentials niemals "*": Frontend-Dev-URL exakt angeben
        cfg.setAllowedOrigins(List.of("http://localhost:4200"));

        // Übliche Methoden fürs SPA
        cfg.setAllowedMethods(List.of("GET","POST","PUT","PATCH","DELETE","OPTIONS"));

        // Erlaubte Header (bei Bedarf erweitern)
        cfg.setAllowedHeaders(List.of("Content-Type","Authorization","X-Requested-With"));

        // Cookies/Session/JWT-Cookies erlauben (wenn ihr das später nutzt)
        cfg.setAllowCredentials(true);

        var src = new UrlBasedCorsConfigurationSource();
        // global (du kannst auch "/api/**" nehmen)
        src.registerCorsConfiguration("/**", cfg);
        return src;
    }
}


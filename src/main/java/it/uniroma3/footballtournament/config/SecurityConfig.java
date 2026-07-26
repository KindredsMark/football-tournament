package it.uniroma3.footballtournament.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
public class SecurityConfig {


    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();

    }



    @Bean
    public DaoAuthenticationProvider authenticationProvider(
            CustomUserDetailsService customUserDetailsService,
            PasswordEncoder passwordEncoder) {


        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(customUserDetailsService);


        provider.setPasswordEncoder(passwordEncoder);


        return provider;

    }



    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            DaoAuthenticationProvider authenticationProvider)
            throws Exception {


        http
                .authenticationProvider(authenticationProvider)


                .authorizeHttpRequests(auth -> auth



                        /* =========================
                           API REACT PUBBLICHE
                           ========================= */

                        .requestMatchers(
                                "/api/teams/search",
                                "/api/**"
                        ).permitAll()



                        /* =========================
                           RISORSE STATICHE REACT
                           ========================= */

                        .requestMatchers(
                                "/react/**",
                                "/css/**",
                                "/js/**",
                                "/images/**",
                                "/sfondo.png",
                                "/style.css"
                        ).permitAll()



                        /* =========================
                           REGISTRAZIONE E PAGINA RICERCA
                           ========================= */

                        .requestMatchers(
                                "/",
                                "/home",
                                "/register",
                                "/search"
                        ).permitAll()



                        /* =========================
                           OPERAZIONI DI SCRITTURA
                           SOLO ADMIN
                           ========================= */

                        .requestMatchers(
                                HttpMethod.POST,

                                "/tournaments",
                                "/teams",
                                "/players",
                                "/referees",
                                "/matches"

                        ).hasRole("ADMIN")



                        /* =========================
                           GESTIONE ADMIN
                           ========================= */

                        .requestMatchers(

                                "/tournaments/new",
                                "/tournaments/*/edit",
                                "/tournaments/*/delete",

                                "/teams/new",
                                "/teams/*/edit",
                                "/teams/*/delete",

                                "/players/new",
                                "/players/*/edit",
                                "/players/*/delete",

                                "/referees/new",
                                "/referees/*/edit",
                                "/referees/*/delete",

                                "/matches/new",
                                "/matches/*/edit",
                                "/matches/*/delete"

                        ).hasRole("ADMIN")



                        /* =========================
                           COMMENTI
                           ========================= */

                        .requestMatchers(
                                "/comments/**"

                        ).hasAnyRole("USER", "ADMIN")



                        /* =========================
                           ALTRE PAGINE PUBBLICHE
                           ========================= */

                        .requestMatchers(

                                "/tournaments",
                                "/tournaments/*",

                                "/teams",
                                "/teams/*",

                                "/players",
                                "/players/*",

                                "/referees",
                                "/referees/*",

                                "/matches",
                                "/matches/*"

                        ).permitAll()



                        .anyRequest().authenticated()

                )



                .formLogin(Customizer.withDefaults())



                .logout(Customizer.withDefaults());


        return http.build();

    }

}
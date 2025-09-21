package com.MascotasPerdidas.seguridad;



import org.springframework.context.annotation.Bean;

import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;



@Configuration

@EnableWebSecurity

public class SecurityConfig {



    @Bean

    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http

                .authorizeHttpRequests(authorize -> authorize

                        .requestMatchers("/","/login", "/css/**", "/js/**", "/imagenes/**", "/webjars/**").permitAll()

                        .requestMatchers("/formularioRol", "/guardarRol", "/editarRol/{id}", "/eliminarRol/{id}", "/listaRoles")

                        .hasRole("ADMINISTRADOR")

                        .requestMatchers("/usuarios/**").hasRole("ADMINISTRADOR")

                        .requestMatchers("/mascotas/**", "/mensajes/**", "/ubicaciones/**")

                        .hasAnyRole("ADMINISTRADOR", "USUARIO", "VOLUNTARIO")

                        .requestMatchers(

                                "/formularioMascota", "/guardarMascota", "/editarMascota/{id}", "/eliminarMascota/{id}", "/listaMascotas",

                                "/formularioMensaje", "/guardarMensaje", "/editarMensaje/{id}", "/eliminarMensaje/{id}", "/listaMensajes",

                                "/formularioUbicacion", "/guardarUbicacion", "/editarUbicacion/{id}", "/eliminarUbicacion/{id}", "/listaUbicaciones",

                                "/formularioUsuario", "/guardarUsuario", "/editarUsuario/{id}", "/eliminarUsuario/{id}", "/listaUsuarios"

                        ).hasAnyRole("ADMINISTRADOR", "USUARIO", "VOLUNTARIO")



                        .requestMatchers("/home", "/", "/bienvenida").authenticated()

                        .anyRequest().denyAll()

                )

                .formLogin(form -> form

                        .loginPage("/login")

                        .loginProcessingUrl("/login")

                        .defaultSuccessUrl("/home", true)

                        .failureUrl("/login?error")

                        .permitAll()

                )

                .logout(logout -> logout

                        .logoutUrl("/logout")

                        .logoutSuccessUrl("/login?logout")

                        .permitAll()

                );

        return http.build();

    }

    @Bean

    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();

    }

}
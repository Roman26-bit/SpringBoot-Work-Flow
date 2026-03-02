package spring.boot.config;

import lombok.AllArgsConstructor;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import spring.boot.security.JwtAuthenticationFilter;
import spring.boot.security.Permission;
import spring.boot.security.StudentUserDetailsService;

import java.net.http.HttpRequest;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@AllArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtFilter;
    private final StudentUserDetailsService userDetailsService;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf(AbstractHttpConfigurer::disable)//csrf is desabled
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)//session is become stateless
                )
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/**").permitAll()
                        .anyRequest().authenticated() //all the url's must be Authenticated accept "/auth/**" this url
                )
                .userDetailsService(userDetailsService)//collect the data of the user for the authenticated purpose from userDetailsService
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);//the jwt filter is need to be executed before the UsernamePasswordAuthenticationFilteris executed
        return http.build();//combine all those things and bind with http security
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }//using  BCryptPasswordEncoder() to encode and decode



    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
//     for the above function spring will inject the AuthenticationConfiguration config automatically
//     the AuthenticationConfiguration config is combination of so many things as fallows
//                                        ||
//                    UserDetailsService => Load user from DB we already told to use this to get any kind of user details is needed so spring using this
//                      Password Encoder => Compare raw vs encoded password
//                AuthenticationProvider => Performs authentication logic
//                      Provider manager => Performs authentication logic provider manager comes with "DaoAuthenticationProvider => Default provider using DB"

//                  AuthenticationManager Delegates authentication

//     using config.getAuthenticationManager() the AuthenticationConfiguration wires everything provided by the spring and returns
//     after that AuthenticationManager bean is created with all this features





//                    flow
//    @Bean
//    public UserDetailsService userDetailsService() { ... }
//
//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }
//
//    DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
//    provider.setUserDetailsService(userDetailsService);
//    provider.setPasswordEncoder(passwordEncoder);
//
//    AuthenticationManager manager = new ProviderManager(List.of(daoAuthenticationProvider));


//    AuthenticationManager
//       └── ProviderManager
//             └── DaoAuthenticationProvider
//                   ├── UserDetailsService
//                   └── PasswordEncoder
//


}

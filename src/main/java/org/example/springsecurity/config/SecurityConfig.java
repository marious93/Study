package org.example.springsecurity.config;

import org.example.springsecurity.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {


    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

//    @Override
//    public void configure(AuthenticationManagerBuilder auth) throws Exception { //Аутентификация
//        auth.inMemoryAuthentication()
//                .withUser("u1")
//                .password("p1")
//                .authorities("ROLE_USER")
//                .and()
//                .withUser("u2")
//                .password("p2")
//                .authorities("ROLE_ADMIN");
//    }

    @Autowired
    private CustomAuthencationProvider customAuthencationProvider;

    @Override
    public void configure(AuthenticationManagerBuilder auth) throws Exception {
        //и добавляем его сюда
        auth.authenticationProvider(customAuthencationProvider);
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception { //Авторизация
        http.authorizeRequests()
                .antMatchers("/admin/**").hasRole( "ADMIN")
              //  .antMatchers("/user/**").hasAnyRole("USER", "ADMIN")
                .antMatchers("/user/**").authenticated()
                .antMatchers("/**").permitAll()
                .and().formLogin().defaultSuccessUrl("/user");
    }

}
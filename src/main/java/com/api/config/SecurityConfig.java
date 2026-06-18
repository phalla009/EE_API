//package com.api.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//@EnableWebSecurity
//public class SecurityConfig {
//
//	@Bean
//	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//		http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(auth -> auth
//
//				.requestMatchers("/", "/index", "/category", "/product", "/user", "/role", "/addcategory").permitAll()
//
//				.requestMatchers("/**", "/js/**", "/images/**").permitAll().requestMatchers("/api/auth/login")
//				.permitAll().anyRequest().authenticated()).formLogin(form -> form.loginPage("/").permitAll())
//				.logout(logout -> logout.logoutUrl("/logout").logoutSuccessUrl("/").permitAll());
//
//		return http.build();
//	}
//}

package com.api.config;

import com.api.security.JwtAuthFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	private final JwtAuthFilter jwtAuthFilter;

	public SecurityConfig(JwtAuthFilter jwtAuthFilter) {
		this.jwtAuthFilter = jwtAuthFilter;
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable())
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.authorizeHttpRequests(auth -> auth
						.requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll()
						// អនុញ្ញាតឱ្យចូលមើលតែ Login Page, API Login និង Static Files
						.requestMatchers("/", "/api/auth/login", "/js/**", "/css/**", "/images/**").permitAll()
						// Page ផ្សេងទៀត (index, category, product, user, role...) ត្រូវតែ Authenticated
						.anyRequest().authenticated())
				// បន្ថែម Filter របស់ដើងដើម្បីឆែក Token មុនពេល Spring Security ធ្វើការ
				.addFilterBefore(jwtAuthFilter,
						org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}
}
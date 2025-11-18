package ma.ensaf.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import ma.ensaf.service.UserDetails;

@Configuration
public class SecurityConfig {

	private final UserDetails userDetailsService;
	public SecurityConfig(UserDetails userDetailsService) {
		this.userDetailsService = userDetailsService;
	}
	
	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	DaoAuthenticationProvider authProvider() {
		
		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
		authProvider.setUserDetailsService(userDetailsService);
		authProvider.setPasswordEncoder(passwordEncoder());
		
		return authProvider;
	}
	
	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		
		http.authenticationProvider(authProvider())
			.authorizeHttpRequests(auth -> auth
					.requestMatchers("/login").permitAll()
					.requestMatchers("/admin").hasRole("ADMIN")
					.anyRequest().authenticated())
			.formLogin(form -> form
					.loginPage("/login")
					.defaultSuccessUrl("/home", true)
					.permitAll())
			.logout(logout -> logout.permitAll())
			.csrf(csrf -> csrf.disable());
		
		return http.build();
	}
}

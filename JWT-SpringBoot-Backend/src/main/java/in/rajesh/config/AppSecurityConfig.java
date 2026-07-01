package in.rajesh.config;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import in.rajesh.filter.TokenValidationFilter;
import in.rajesh.service.StudentService;

@Configuration
@EnableWebSecurity
public class AppSecurityConfig {
	
	@Autowired
	private StudentService service;
	
	@Autowired
	private TokenValidationFilter filter;
	
	@Bean
	public PasswordEncoder pwdEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationProvider authenticationProvider() {
		
		DaoAuthenticationProvider authProvider =  new DaoAuthenticationProvider(service);
		
		authProvider.setPasswordEncoder(pwdEncoder());
		
		return authProvider;
	}
	
	@Bean
	public AuthenticationManager authManager(AuthenticationConfiguration config) throws Exception {
		
		return config.getAuthenticationManager();
		
	}
	
	@Bean
	public SecurityFilterChain security(HttpSecurity http) throws Exception {
		return 
				http.csrf(csrf->csrf.disable())
				    .cors(cors->{})
				
				.authorizeHttpRequests(auth->auth
						.requestMatchers("/api/register","/api/login").permitAll()
						.requestMatchers("/api/**")
						.authenticated()
				  )
				 .sessionManagement(sesson->sesson
						 .sessionCreationPolicy(SessionCreationPolicy.STATELESS) )
				 .authenticationProvider(authenticationProvider())
				 .addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class)
				 .build();
	
	}
	
	

}

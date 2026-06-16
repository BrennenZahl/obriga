package com.xaglo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
// Correct import for Spring Security 5.x and 6.x
import org.springframework.security.web.access.AccessDeniedHandler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
   
   //Does this use-hypothesis dictate requirements?    
   private String[] anyDefaultRoles ;
   public final static String defaultRole = "ADMIN"; 
   public final static String INDEX = "operation_revelation";
   public final static String AUTH_ADMIN_OPERATE = "admin/operate/**";    
   public final static String AUTH_ADMIN_DETERMINE = "admin/determine/**";
   public final static String AUTH_ADMIN_REVEAL = "admin/reveal/**";
   private static final Logger log = LoggerFactory.getLogger(SecurityConfig.class);

	
   public SecurityConfig(){
      log.info("<<SecurityConfig constructed>>");
      return;
   }
   

   public SecurityConfig( final String[] defRoles ){
	
	int nDefRoles = getArrayCount( defRoles );
	
	anyDefaultRoles = new String[nDefRoles+1];
		
	java.lang.System.arraycopy(defRoles, 0, anyDefaultRoles, (nDefRoles+1), (nDefRoles+1));

	log.info("<<SecurityConfig constructed with >>");
		
      return;
   }   

	
@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
   	log.info("SecurityConfig.filterChain>>");

	http.authorizeRequests(auth -> auth
	.antMatchers( "/admin/operate/**",
	"/admin/determine/**",
	"/admin/reveal/**")
	.authenticated()
	.anyRequest()
	.permitAll()
	);

	/* ... your authorization rules (authorizeHttpRequests) .exceptionHandling(exception -> 
		exception .accessDeniedPage("/access-denied") // The URL to redirect to );
	.exceptionHandling() .accessDeniedHandler(new CustomAccessDeniedHandler())
	*/	
	
	// http.exceptionHandling(exception -> exception .accessDeniedPage("/access-denied"));

	http.exceptionHandling(exception -> exception .accessDeniedHandler(customAccessDeniedHandler()) );
	
	return http.build();
}

   
   
private static int getArrayCount( final String[] arr ){
    
	int noElements = -1;
	
	log.info("<--> getArrayCount>");
    
	if( arr == null ) 
	{
	  log.info("<null arr>\n");
	  
    	  return noElements;
	}

	int count = (arr.length > 0) ? arr.length : 0 ;
      
    	log.info("<getArrayCount, "+count+"<-->\n");
    	
	return count;
  }  


    /*AccessDeniedHandler:*/

    @Bean
    AccessDeniedHandler customAccessDeniedHandler() {
        return (request, response, accessDeniedException) -> {
            // You can add custom logging or logic here
            System.out.println("Access denied for user: " + request.getUserPrincipal().getName());
            
            // Redirect to your custom page
            response.sendRedirect("/access-denied");
        };
    }

};

/*@SpringBootTest
@AutoConfigureMockMvc
class SecurityTests {
@Autowired
private MockMvc mockMvc;
@Test
void whenAccessPublic_thenOk() throws Exception {
mockMvc.perform(get("/public/hello"))
.andExpect(status().isOk());
}
@Test
void whenAccessAdminWithoutAuth_thenUnauthorized() throws Exception {
mockMvc.perform(get("/admin/panel"))
.andExpect(status().isUnauthorized());
}
}
*/

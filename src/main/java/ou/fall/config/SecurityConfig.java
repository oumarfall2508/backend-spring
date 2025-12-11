package ou.fall.config;



import java.util.Arrays;

//@Configuration
//@EnableWebSecurity
//@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
//        return httpSecurity
//                .cors(Customizer.withDefaults())
//                .sessionManagement(sm->sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//                .csrf(csrf->csrf.disable())
//                .authorizeHttpRequests(ar-> ar.requestMatchers("/students/**","/swagger-ui/**", "/v3/**").permitAll())
//                .authorizeHttpRequests(ar-> ar.anyRequest().authenticated())
//                .oauth2ResourceServer(o2rs->o2rs.jwt(Customizer.withDefaults()))
//                .build();
//    }
//
//    @Bean
//    public CorsConfigurationSource corsConfigurationSource(){
//        CorsConfiguration configuration = new CorsConfiguration();
//        configuration.setAllowedOrigins(Arrays.asList("*"));
//        configuration.setAllowedMethods(Arrays.asList("*"));
//        configuration.setAllowedHeaders(Arrays.asList("*"));
//        configuration.setExposedHeaders(Arrays.asList("*"));
//        UrlBasedCorsConfigurationSource source =  new UrlBasedCorsConfigurationSource();
//        source.registerCorsConfiguration("/**", configuration);
//        return  source;
//    }
}

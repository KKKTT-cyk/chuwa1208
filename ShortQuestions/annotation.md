### 1. `@EnableWebSecurity`
```java
@EnableWebSecurity
public class SecurityConfig {}
```

### 2. `@Configuration`
```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {}
```

### 3. `@Bean`

```java
@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    return http.build();
}
```

### 4. `@EnableMethodSecurity`
```java
@EnableMethodSecurity(prePostEnabled = true)
```

### 5. `@AuthenticationPrincipal`
```java
@GetMapping("/me")
public UserDetails me(@AuthenticationPrincipal UserDetails user) {
    return user;
}
```

### 6. `@CurrentSecurityContext`
```java
@GetMapping("/context")
public SecurityContext context(
    @CurrentSecurityContext SecurityContext context) {
    return context;
}
```

### 7. `@PreAuthorize`
```java
@PreAuthorize("hasRole('ADMIN')")
@GetMapping("/admin")
public String adminOnly() {
    return "admin";
}
```

### 8. `@PostAuthorize`
```java
@PostAuthorize
@PostAuthorize("returnObject.owner == authentication.name")
public Post getPost() {
    return post;
}
```

### 9. `@RestController`
```java
@RestController
public class UserController {}
```

### 10. `@RequestMapping`
```java
@RequestMapping("/api/v1/users")
public class UserController {}
```

### 11. `@GetMapping / @PostMapping`
```java
@GetMapping("/profile")
public User profile() {}
```



package net.bouraoui.authenticationservice.Security;

import org.springframework.beans.factory.annotation.Value;

public class JwtUtils {

    @Value("${app.jwtSecret}")
    private String jwtSecret;
}

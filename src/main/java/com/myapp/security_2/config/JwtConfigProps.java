package com.myapp.security_2.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties("jwt.token")
public class JwtConfigProps {
	private long validity;
	private String secretKey;
}

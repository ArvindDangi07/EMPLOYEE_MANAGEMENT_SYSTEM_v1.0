package com.Api_Gateway.config;

import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class JwtGatewayFilter implements GlobalFilter {

    @Autowired
    JwtUtil jwtUtil;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange,
                             GatewayFilterChain chain) {

        String path = exchange.getRequest().getURI().getPath();

        // Skip auth service
        if(path.startsWith("/auth/"))
            return chain.filter(exchange);

        String header = exchange.getRequest()
                .getHeaders()
                .getFirst(HttpHeaders.AUTHORIZATION);

        if(header == null || !header.startsWith("Bearer ")) {
            System.out.println("Authorization header not found");
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        String token = header.substring(7);

        try {
            Claims claims = jwtUtil.validateToken(token);

            // Forward important claims to downstream service
            ServerWebExchange mutatedExchange = exchange.mutate()
                    .request(r -> r.header("X-EMAIL", claims.getSubject())
                            .header("X-ROLE", claims.get("role", String.class)))
                    .build();

            return chain.filter(mutatedExchange);

        } catch(Exception e){
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            System.out.println("Invalid token: " + e.getMessage());
            return exchange.getResponse().setComplete();
        }
    }
}
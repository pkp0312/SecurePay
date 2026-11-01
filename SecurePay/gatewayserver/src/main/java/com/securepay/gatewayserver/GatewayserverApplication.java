package com.securepay.gatewayserver;

import java.time.Duration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.cloud.gateway.filter.ratelimit.RedisRateLimiter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

import org.springframework.http.HttpMethod;

import reactor.core.publisher.Mono;

@SpringBootApplication
public class GatewayserverApplication {

	public static void main(String[] args) {
		SpringApplication.run(GatewayserverApplication.class, args);
	}

	@Bean 
	public RouteLocator routeLocator(RouteLocatorBuilder routeLocatorBuilder)
	{
		return routeLocatorBuilder.routes()
				.route(p -> p
							  .path("/securepay/accounts/**")
							  .filters(f -> f.rewritePath("/securepay/accounts/(?<segment>.*)","/${segment}")
							  				 .circuitBreaker(config -> config.setName("AccountsCircuitBreaker")
											    .setFallbackUri("/forward:/contactSupport"))
											 .retry(retryConfig -> retryConfig.setRetries(3)
																			   .setMethods(HttpMethod.GET)
																			   .setBackoff(Duration.ofMillis(100),Duration.ofMillis(1000),2,true)
																			)	
											 .requestRateLimiter(config -> config.setRateLimiter(redisRateLimiter())
																				 .setKeyResolver(keyResolver())
											)
							    )
							  .uri("lb://ACCOUNTS")
				)
				.route(p -> p
							  .path("/securepay/payments/**")
							  .filters(f -> f.rewritePath("/securepay/payments/(?<segment>.*)","/${segment}")
											 .circuitBreaker(config -> config.setName("paymentsCircuitBreaker")
												.setFallbackUri("/forward:/contactSupport"))
											.retry(retryConfig -> retryConfig.setRetries(3)
																			   .setMethods(HttpMethod.GET)
																			   .setBackoff(Duration.ofMillis(100),Duration.ofMillis(1000),2,true)
																			)	
											.requestRateLimiter(config -> config.setRateLimiter(redisRateLimiter())
																				 .setKeyResolver(keyResolver())
											)		
								)
							  .uri("lb://PAYMENTS")
				)
				.route(p -> p
							  .path("/securepay/frauds/**")
							  .filters(f -> f.rewritePath("/securepay/frauds/(?<segment>.*)","/${segment}")
											 .circuitBreaker(config -> config.setName("FraudsCircuitBreaker")
												.setFallbackUri("/forward:/contactSupport"))
											  .retry(retryConfig -> retryConfig.setRetries(3)
																			   .setMethods(HttpMethod.GET)
																			   .setBackoff(Duration.ofMillis(100),Duration.ofMillis(1000),2,true)
																			)	
											  .requestRateLimiter(config -> config.setRateLimiter(redisRateLimiter())
																				 .setKeyResolver(keyResolver())
											)
								)
							  .uri("lb://FRAUDS")
				)
				.build();
	}

	@Bean 
	RedisRateLimiter redisRateLimiter(){
		return new RedisRateLimiter(1, 2, 1);
	}

	@Bean 
	KeyResolver keyResolver(){
		return exchange -> Mono.justOrEmpty(exchange.getRequest().getHeaders().getFirst("user"))
							   .defaultIfEmpty("anonymous");
	}
}

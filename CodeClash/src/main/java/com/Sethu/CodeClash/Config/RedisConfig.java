package com.Sethu.CodeClash.Config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.core.StringRedisTemplate;

@Configuration
public class RedisConfig {

    // db0 — match / pairing queue
    @Bean
    public StringRedisTemplate matchRedisTemplate(
            @Value("${match.redis.host}") String host,
            @Value("${match.redis.port}") int port,
            @Value("${match.redis.database}") int database) {
        return new StringRedisTemplate(connectionFactory(host, port, database));
    }

    // db1 — username -> websocket session id
    @Bean
    public StringRedisTemplate socketRedisTemplate(
            @Value("${userToSocket.redis.host}") String host,
            @Value("${userToSocket.redis.port}") int port,
            @Value("${userToSocket.redis.database}") int database) {
        return new StringRedisTemplate(connectionFactory(host, port, database));
    }

    private RedisConnectionFactory connectionFactory(String host, int port, int database) {
        RedisStandaloneConfiguration cfg = new RedisStandaloneConfiguration(host, port);
        cfg.setDatabase(database);
        LettuceConnectionFactory factory = new LettuceConnectionFactory(cfg);
        factory.afterPropertiesSet();
        return factory;
    }
}

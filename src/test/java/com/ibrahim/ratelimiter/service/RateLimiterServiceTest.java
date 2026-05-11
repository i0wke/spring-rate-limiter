package com.ibrahim.ratelimiter.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RateLimiterServiceTest {

    @Mock
    private StringRedisTemplate redisTemplate;

    @Mock
    private ValueOperations<String, String> valueOperations;

    @InjectMocks
    private RateLimiterService rateLimiterService;

    @Test
    void shouldAllowRequestWhenWithinLimit() {

        when(redisTemplate.opsForValue())
                .thenReturn(valueOperations);

        when(valueOperations.increment(anyString()))
                .thenReturn(50L);

        boolean result = rateLimiterService.isAllowed("ibrahim");

        assertTrue(result);
    }

    @Test
    void shouldBlockRequestWhenLimitExceeded() {

        when(redisTemplate.opsForValue())
                .thenReturn(valueOperations);

        when(valueOperations.increment(anyString()))
                .thenReturn(101L);

        boolean result = rateLimiterService.isAllowed("ibrahim");

        assertFalse(result);
    }
}
package com.demo.redis_app;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final StringRedisTemplate redis;

    public HelloController(StringRedisTemplate redis) {
        this.redis = redis;
    }

    @GetMapping("/hits")
    public String hits() {
        Long count = redis.opsForValue().increment("hits");
        return "Page visited " + count + " times\n";
    }

    @GetMapping("/set/{key}/{value}")
    public String set(@PathVariable String key, @PathVariable String value) {
        redis.opsForValue().set(key, value);
        return "Saved " + key + "=" + value + "\n";
    }

    @GetMapping("/get/{key}")
    public String get(@PathVariable String key) {
        String value = redis.opsForValue().get(key);
        return key + "=" + (value == null ? "(not found)" : value) + "\n";
    }
}

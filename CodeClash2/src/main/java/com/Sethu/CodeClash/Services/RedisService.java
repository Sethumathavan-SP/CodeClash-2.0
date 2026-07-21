package com.Sethu.CodeClash.Services;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisService {

    private static final String WAITING_QUEUE = "waiting:queue";

    private final StringRedisTemplate matchRedis;   // db0
    private final StringRedisTemplate socketRedis;  // db1

    public RedisService(@Qualifier("matchRedisTemplate") StringRedisTemplate matchRedis,
                        @Qualifier("socketRedisTemplate") StringRedisTemplate socketRedis) {
        this.matchRedis = matchRedis;
        this.socketRedis = socketRedis;
    }

    // --- Pairing queue (db0) — usernames only; match records live in Postgres ---

    public void enqueueWaiting(String username) {
        matchRedis.opsForList().rightPush(WAITING_QUEUE, username);
    }

    /** Atomically pops the oldest waiting username, or null if the queue is empty. */
    public String pollWaiting() {
        return matchRedis.opsForList().leftPop(WAITING_QUEUE);
    }

    public void removeWaiting(String username) {
        matchRedis.opsForList().remove(WAITING_QUEUE, 0, username);
    }

    // --- Username -> websocket session id (db1) ---

    public void saveSession(String username, String sessionId) {
        socketRedis.opsForValue().set(username, sessionId);
    }

    public String getSession(String username) {
        return socketRedis.opsForValue().get(username);
    }

    public void removeSession(String username) {
        socketRedis.delete(username);
    }
}

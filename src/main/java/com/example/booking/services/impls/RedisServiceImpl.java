package com.example.booking.services.impls;

import com.example.booking.entities.Booking;
import com.example.booking.services.RedisService;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

@Service
public class RedisServiceImpl implements RedisService {

    private final RedisTemplate<String, Object> redisTemplate;
    private final Logger logger = Logger.getLogger(RedisServiceImpl.class.getName()); // Thêm Logger

    public RedisServiceImpl(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public <T> void setValue(String key, T data) {
        redisTemplate.opsForValue().set(key, data);
        logger.info("Stored value in Redis with key: " + key); // Log khi lưu
    }

    @Override
    public <T> void setValue(String key, T data, int expireDuration) {
        redisTemplate.opsForValue().set(key, data, expireDuration, TimeUnit.SECONDS);
        logger.info("Stored value in Redis with key: " + key + ", TTL: " + expireDuration + " seconds"); // Log với TTL
    }

    @Override
    public <T> T getValue(String key, Class<T> type) {
        Object value = redisTemplate.opsForValue().get(key);
        if (value != null && type.isInstance(value)) {
            logger.info("Retrieved value from Redis with key: " + key); // Log khi lấy
            return type.cast(value);
        }
        logger.warning("No value found in Redis for key: " + key); // Log khi không tìm thấy
        return null;
    }

    @Override
    public void deleteKey(String key) {
        redisTemplate.delete(key);
        logger.info("Deleted key from Redis: " + key); // Log khi xóa
    }

    @Override
    public void cacheScheduledBooking(Booking booking, long ttlSeconds) {
        String key = "scheduled:booking:" + booking.getBookingId();
        redisTemplate.opsForValue().set(key, booking, ttlSeconds, TimeUnit.SECONDS);
        logger.info("Cached scheduled booking in Redis with key: " + key + ", bookingId: " + booking.getBookingId() + ", TTL: " + ttlSeconds + " seconds"); // Log khi lưu booking
    }

    @Override
    public Booking getScheduledBooking(Long bookingId) {
        String key = "scheduled:booking:" + bookingId;
        return getValue(key, Booking.class);
    }

    @Override
    public void removeScheduledBooking(Long bookingId) {
        String key = "scheduled:booking:" + bookingId;
        deleteKey(key);
    }
}

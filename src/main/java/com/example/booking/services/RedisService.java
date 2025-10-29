package com.example.booking.services;

import com.example.booking.entities.Booking;

public interface RedisService {

    <T> void setValue(final String key, T data);

    <T> void setValue(final String key, T data, int expireDuration);

    <T> T getValue(final String key, Class<T> type);

    void deleteKey(final String key);

    void cacheScheduledBooking(Booking booking, long ttlSeconds);

    Booking getScheduledBooking(Long bookingId);

    void removeScheduledBooking(Long bookingId);
}

package com.example.booking.services.Impls;

import com.example.booking.services.RedisService;

public class RedisServiceImpl implements RedisService {

    

    @Override
    public <T> void setValue(String key, T data) {

    }

    @Override
    public <T> void setValue(String key, T data, int expireDuration) {

    }

    @Override
    public <T> T getValue(String key, Class<T> type) {
        return null;
    }

    @Override
    public void deleteKey(String key) {

    }
}

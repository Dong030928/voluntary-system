package com.sdau.demos.service;

import java.util.Map;

public interface RegisterService {
    public Map<String, Object> register(String username, String password, String confirmPassword);
}

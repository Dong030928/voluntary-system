package com.sdau.demos.service;

import java.util.Map;

public interface LoginService {
    public Map<String, String> getToken(String username, String password);
    public Map<String, Object> modifyPassword(String username, String password, String confirmPassword);
}

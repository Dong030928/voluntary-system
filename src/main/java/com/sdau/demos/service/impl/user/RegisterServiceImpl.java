package com.sdau.demos.service.impl.user;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sdau.demos.mapper.UserMapper;
import com.sdau.demos.pojo.User;
import com.sdau.demos.service.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RegisterServiceImpl implements RegisterService {
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Map<String, Object> register(String username, String password, String confirmedPassword) {
        Map<String, Object> map = new HashMap<>();
        if (username == null) {
            map.put("message", "用户名不能为空");
            return map;
        }
        if (password == null || confirmedPassword == null) {
            map.put("message", "密码不能为空");
            return map;
        }

        username = username.trim();
        if (username.length() == 0) {
            map.put("message", "用户名不能为空");
            return map;
        }

        if (password.length() == 0 || confirmedPassword.length() == 0) {
            map.put("message", "密码不能为空");
            return map;
        }

        if (username.length() > 100) {
            map.put("message", "用户名长度不能大于100");
            return map;
        }

        if (password.length() > 20 || confirmedPassword.length() > 20) {
            map.put("message", "密码长度不能大于20");
            return map;
        }

        if (!password.equals(confirmedPassword)) {
            map.put("message", "两次输入的密码不一致");
            return map;
        }

        if (password.length() < 6) {
            map.put("message", "密码长度太短！");
            return map;
        }

        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        List<User> users = userMapper.selectList(queryWrapper);
        if (!users.isEmpty()) {
            map.put("message", "用户名已存在");
            return map;
        }

        String encodedPassword = passwordEncoder.encode(password);
        User user = new User(null, username, encodedPassword);
        userMapper.insert(user);

        map.put("message", "register success");

        return map;
    }
}

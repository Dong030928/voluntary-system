package com.sdau.demos.service.impl.user;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sdau.demos.mapper.UserMapper;
import com.sdau.demos.pojo.User;
import com.sdau.demos.service.LoginService;
import com.sdau.demos.service.impl.utils.UserDetailsImpl;
import com.sdau.demos.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class LoginServiceImpl implements LoginService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Map<String, String> getToken(String username, String password) {
        UsernamePasswordAuthenticationToken authenticationToken =
                new UsernamePasswordAuthenticationToken(username, password);

        Authentication authenticate = authenticationManager.authenticate(authenticationToken);
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticate.getPrincipal();
        User user = loginUser.getUser();

        String jwt = JwtUtil.createJWT(user.getId().toString());

        Map<String, String> map = new HashMap<>();
        map.put("message", "success");
        map.put("token", jwt);

        return map;
    }

    @Override
    public Map<String, Object> modifyPassword(String username, String password, String confirmedPassword) {
        Map<String, Object> map = new HashMap<>();
        if (username == null) {
            map.put("message", "请输入需要修改的账户名！");
            return map;
        }

        if (password == null || confirmedPassword == null) {
            map.put("message", "请输入要修改的密码！");
            return map;
        }

        // 判定空格无效
        username = username.trim();
        if (username.length() == 0) {
            map.put("message", "请输入需要修改的账户名！");
            return map;
        }

        if (password.length() == 0 || confirmedPassword.length() == 0) {
            map.put("message", "请输入要修改的密码！");
            return map;
        }

        if (username.length() > 100) {
            map.put("message", "用户名长度不能超过100！");
            return map;
        }

        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        List<User> users = userMapper.selectList(queryWrapper);
        if (users.isEmpty()) {
            map.put("message", "无效用户名！");
            return map;
        }

        if (password.length() > 20 || confirmedPassword.length() > 20) {
            map.put("message", "密码长度不能超过20！");
            return map;
        }

        if (!password.equals(confirmedPassword)) {
            map.put("message", "两次输入的密码不一致！");
            return map;
        }

        String encodedPassword = passwordEncoder.encode(password);
        User user = new User(null, username, encodedPassword);
        userMapper.update(user, queryWrapper);

        map.put("message", "modify success");

        return map;
    }
}

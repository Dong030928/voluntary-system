package com.sdau.demos.controller;


import com.sdau.demos.commmon.Result;
import com.sdau.demos.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class LoginController {

    @Autowired
    private LoginService loginService;

    @PostMapping("/user/account/token")
    public Result getToken(@RequestParam Map<String, String> map) {
        String username = map.get("username");
        String password = map.get("password");

        System.out.println(username + " " + password);

        return Result.success(loginService.getToken(username, password));
    }

    @PostMapping("/user/account/modify")
    public Result modifyPassword(@RequestParam Map<String, String> map) {
        String username = map.get("username");
        String password = map.get("password");
        String confirmPassword = map.get("confirmPassword");

        return Result.success(loginService.modifyPassword(username, password, confirmPassword));
    }
}

package com.sdau.demos.controller;


import com.sdau.demos.common.Result;
import com.sdau.demos.pojo.User;
import com.sdau.demos.service.InfoService;
import com.sdau.demos.service.impl.utils.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {

    @Autowired
    private InfoService infoService;

    @GetMapping("user/account/info")
    public Result getInfo() {
        return Result.success(infoService.getInfo());
    }

}

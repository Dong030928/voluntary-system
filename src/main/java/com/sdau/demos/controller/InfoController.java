package com.sdau.demos.controller;


import com.sdau.demos.commmon.Result;
import com.sdau.demos.service.InfoService;
import org.springframework.beans.factory.annotation.Autowired;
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

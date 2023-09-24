package com.sdau.gksystem.controller;

import com.sdau.demos.commmon.R;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/vue")
public class VueController {
@GetMapping("/list")
    R<String> list(){
return R.success("asadasd") ;
}

}

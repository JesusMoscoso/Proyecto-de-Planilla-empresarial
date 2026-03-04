package com.ina.planillaU.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeControler {

    @GetMapping("/") 
    public String inicio(){
        return "index";
    }   
}

package com.example.sd20302.BTVN;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/ctrl")
public class okController {
    @PostMapping("/ok")
    public String m1(Model model) {
        model.addAttribute("method", "m1()");
        return "/lab/ok";
    }

    @GetMapping("/ok")
    public String m2(Model model) {
        model.addAttribute("method", "m2()");
        return "/lab/ok";
    }

    @GetMapping(value = "/ok", params = "x")
    public String m3(Model model) {
        model.addAttribute("method", "m3()");
        return "/lab/ok";
    }
}


package com.example.sd20302.BTVN;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/buoi2")
public class Buoi2Controller {

    @GetMapping("/show-form")
    public String showForm() {
        return "buoi2/form";
    }

    @PostMapping("/tinhtoan")
    public String tinhToan(
            @RequestParam("Soa") double a,
            @RequestParam("Sob") double b,
            Model model
    ) {
        model.addAttribute("Soa", a);
        model.addAttribute("Sob", b);
        model.addAttribute("Tong", a + b);
        model.addAttribute("Hieu", a - b);
        model.addAttribute("Tich", a * b);
        model.addAttribute("Thuong", a / b );

        return "buoi2/tinhtoan";
    }
}


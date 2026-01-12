package com.example.sd20302.lopbuoi2;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/lopbuoi2")
public class LoginController {
    @GetMapping("/show-form")
    public String showForm(){
        return "/lopbuoi2/form";
    }

//    //cach 1: HttpServletRequest
//    @PostMapping("/login")
//    public String login(HttpServletRequest request, Model model){
//        model.addAttribute("user", request.getParameter("user"));
//        model.addAttribute("password", request.getParameter("password"));
//        return  "/lopbuoi2/thongtin";
//    }
//    //cach2: requestparam
//    @PostMapping("/login")
//    public String login(@RequestParam("user") String user,
//                        @RequestParam("password") String pass,
//                        Model model){
//        model.addAttribute("user",user);
//        model.addAttribute("password",pass);
//        return "/lopbuoi2/thongtin";
//    }
//cach2 dung bean class
//    @PostMapping("/login")
//    public String login(Login login, Model model){
//        model.addAttribute("user", login.getUser());
//        model.addAttribute("password",login.getPassword());
//        return ("/lopbuoi2/thongtin");
//
//    }
//path variable
    @GetMapping("/{name}")
    public String demoPathVariable(@PathVariable("name") String name, Model model){
        model.addAttribute("name",name);
        return "/lopbuoi2/demoPathVariable";
    }
}

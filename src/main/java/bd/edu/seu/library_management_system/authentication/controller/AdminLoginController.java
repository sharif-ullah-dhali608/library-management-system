package bd.edu.seu.library_management_system.authentication.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminLoginController {
    @GetMapping("/login")
    public String login() {
        return "authentication/login";
    }

}

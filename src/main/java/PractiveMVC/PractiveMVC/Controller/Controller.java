package PractiveMVC.PractiveMVC.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@org.springframework.stereotype.Controller
public class Controller {

    @GetMapping
    public String getPage(Model model){
        model.addAttribute("labelhome", "HELLO THYMELEAF");
        return "index";
    }
}

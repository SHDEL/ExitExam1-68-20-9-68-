package PractiveMVC.PractiveMVC.Controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import PractiveMVC.PractiveMVC.DataLoader;
import PractiveMVC.PractiveMVC.entity.User;
import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {
     private List<User> users;

    public AuthController() throws Exception {
        this.users = DataLoader.loadUsers();
    }

    // หน้า login form
    @GetMapping("/login")
    public String loginPage() {
        return "login"; // login.html
    }

    // ตรวจสอบ login
    @PostMapping("/login")
    public String loginSubmit(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            HttpSession session,
            Model model) {

        User user = users.stream()
                         .filter(u -> u.getUsername().equals(username) && u.getPassword().equals(password))
                         .findFirst()
                         .orElse(null);

        if (user != null) {
            session.setAttribute("user", user); 
            return "redirect:/"; 
        } else {
            model.addAttribute("message", "Invalid username or password");
            return "login";
        }
    }

    // Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
    
}

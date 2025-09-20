package PractiveMVC.PractiveMVC.Controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import PractiveMVC.PractiveMVC.DataLoader;
import PractiveMVC.PractiveMVC.entity.Pledge;
import PractiveMVC.PractiveMVC.entity.Project;
import PractiveMVC.PractiveMVC.entity.RewardTier;
import PractiveMVC.PractiveMVC.entity.User;
import jakarta.servlet.http.HttpSession;

@Controller
public class ProjectController {

    private List<Project> projects;
    private List<User> users;
    private List<Pledge> pledges;

    public ProjectController() throws Exception {
        try {
            this.projects = DataLoader.loadProjects();
            this.users = DataLoader.loadUsers();
            this.pledges = DataLoader.loadPledges();

            for (Pledge p : pledges) {
                Project project = projects.stream()
                        .filter(pr -> pr.getProjectID() == p.getProjectID())
                        .findFirst().orElse(null);
                if (project != null) {
                    if (project.getPledges() == null) project.setPledges(new java.util.ArrayList<>());
                    project.getPledges().add(p);
                }
            }
        } catch (Exception e) {
            e.printStackTrace(); // แสดง log error
            this.projects = new java.util.ArrayList<>();
            this.users = new java.util.ArrayList<>();
            this.pledges = new java.util.ArrayList<>();
        }
    }

    @GetMapping("/")
    public String getPage(Model model, HttpSession session){
        // model.addAttribute("labelhome", "HELLO THYMELEAF");
        // return "index";
        model.addAttribute("projects", projects);
        model.addAttribute("user", session.getAttribute("user"));
        return "index"; // Thymeleaf template projects.html
    }

    @GetMapping("/projects/{id}")
    public String getProjectDetail(@PathVariable("id") int id, Model model, HttpSession session) {
        Project project = projects.stream()
                                .filter(p -> p.getProjectID() == id)
                                .findFirst()
                                .orElse(null);
        if (project != null) {
            boolean expired = project.checkExpire();
            model.addAttribute("project", project);
            model.addAttribute("expired", expired);
            model.addAttribute("user", session.getAttribute("user")); // เพิ่ม user
            return "project-detail"; 
        }
        return "redirect:/";
    }

    @PostMapping("/projects/support")
    public String supportProject(
            @RequestParam("projectID") int projectID,
            @RequestParam("rewardID") int rewardID,
            @RequestParam("amount") int amount,
            Model model) {

        // หา project และ reward
        Project project = projects.stream()
                                .filter(p -> p.getProjectID() == projectID)
                                .findFirst()
                                .orElse(null);

        if (project == null) {
            model.addAttribute("message", "Project not found.");
            return "redirect:/";
        }

        RewardTier reward = project.getRewardTiers().stream()
                                .filter(r -> r.getRewardID() == rewardID)
                                .findFirst()
                                .orElse(null);

        if (reward == null) {
            model.addAttribute("message", "Reward not found.");
            return "redirect:/projects/" + projectID;
        }

        String status;
        String message;
        // ตรวจสอบกฎ Business Rules
        if (amount < reward.getMin()) {
            status = "rejected";
            reward.incrementRejectedCount();
            message = "Support rejected: amount is less than minimum for this reward.";
        } else if (reward.getRemain() <= 0) {
            status = "rejected";
            reward.incrementRejectedCount();
            message = "Support rejected: no remaining slots for this reward.";
        } else {
            status = "success";
            project.addRecent(amount);   // เพิ่มยอดรวม
            reward.decreaseRemain();     // ลดโควต้า
            message = "Support successful!";
        }

        // สร้าง pledge และเก็บเข้า list
        Pledge pledge = new Pledge(project, LocalDateTime.now(), amount, reward, status);
        pledges.add(pledge);

        model.addAttribute("project", project);
        model.addAttribute("expired", project.checkExpire());
        model.addAttribute("message", message);

        return "project-detail";
    }

    @GetMapping("/statistics")
    public String getStatistics(Model model) {
        long successCount = pledges.stream()
                                   .filter(p -> p.getStatus().equalsIgnoreCase("success"))
                                   .count();
        long rejectedCount = pledges.stream()
                                    .filter(p -> p.getStatus().equalsIgnoreCase("rejected"))
                                    .count();

        model.addAttribute("successCount", successCount);
        model.addAttribute("rejectedCount", rejectedCount);

        return "statistics";
    }

    
}

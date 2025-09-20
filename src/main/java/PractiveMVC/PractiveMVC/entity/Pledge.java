package PractiveMVC.PractiveMVC.entity;

import java.time.LocalDateTime;

public class Pledge {
    private int pledgeID;
    private Project project;
    private String time;
    private LocalDateTime time2;
    private double amount;
    private RewardTier reward;
    private User user;
    private String status;

    public Pledge(){

    }
    public Pledge(int pledgeID, Project project, String time, double amount, RewardTier reward, User user,
            String status) {
        this.pledgeID = pledgeID;
        this.project = project;
        this.time = time;
        this.amount = amount;
        this.reward = reward;
        this.user = user;
        this.status = status;
    }
    public Pledge(Project project, LocalDateTime time, double amount, RewardTier reward, String status ){
        this.project = project;
        this.time2 = time;
        this.amount = amount;
        this.reward = reward;
        this.user = user;
        this.status = status;
        
    }

    public int getPledgeID() {
        return pledgeID;
    }

    public Project getProject() {
        return project;
    }

    public int getProjectID(){
        return project.getProjectID();
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public RewardTier getReward() {
        return reward;
    }

    public void setReward(RewardTier reward) {
        this.reward = reward;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public LocalDateTime getTime2() {
        return time2;
    }
    public void setTime2(LocalDateTime time2) {
        this.time2 = time2;
    }

    
    
}

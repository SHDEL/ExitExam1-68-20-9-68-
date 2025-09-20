package PractiveMVC.PractiveMVC.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;



public class Project {
    private int projectID;
    private String title;
    private double goal;
    private String deadline;
    private int day;
    private int month;
    private int year;
    private String category;
    private double recent;
    private List<RewardTier> rewardTiers;
    private List<Pledge> pledges;
    public Project(){

    }

    public Project(int projectID, String title, double goal, String deadline, String category, double recent,
            List<RewardTier> rewardTiers, List<Pledge> pledges) {
        this.projectID = projectID;
        this.title = title;
        this.goal = goal;
        this.deadline = deadline;
        this.category = category;
        this.recent = recent;
        this.rewardTiers = rewardTiers;
        this.pledges = pledges;
    }

    public int getProjectID() {
        return projectID;
    }

    public String getTitle() {
        return title;
    }

    public double getGoal() {
        return goal;
    }

    public String getDeadline() {
        return deadline;
    }

    public double getRecent() {
        return recent;
    }

    public List<RewardTier> getRewardTiers() {
        return rewardTiers;
    }

    public List<Pledge> getPledges() {
        return pledges;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setGoal(double goal) {
        this.goal = goal;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    public void setRecent(double recent) {
        this.recent = recent;
    }

    public void addRecent(double recent) {
        this.recent += recent;
    }

    public void setRewardTiers(List<RewardTier> rewardTiers) {
        this.rewardTiers = rewardTiers;
    }

    public void setPledges(List<Pledge> pledges) {
        this.pledges = pledges;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
    
    
    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public boolean checkExpire(){
        LocalDate currentDate = LocalDate.now();
        LocalDate expireDate = LocalDate.of(this.year, this.month, this.day);
        boolean expired = expireDate.isBefore(currentDate);
        System.out.println("CurrentDate: " + currentDate);
        System.out.println("ExpireDate: " + expireDate);
        if (expired){
            System.out.println("Already Expire");
            return true;
        }
        System.out.println("Not Expire");
        return false;
    }

    
}

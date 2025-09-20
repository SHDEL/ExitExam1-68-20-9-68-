package PractiveMVC.PractiveMVC.entity;

import java.util.List;



public class RewardTier {
    private int rewardID;
    private String name;
    private double min;
    private int remain;
     // Reward สังกัด Project เดียว
    private Project project;
    // 1 RewardTier มีหลาย Pledge (เลือก reward เดียวกัน)
    private List<Pledge> pledges;
    private int rejectedCount;

    public RewardTier(){

    }

    public RewardTier(int rewardID, String name, double min, int remain, Project project, List<Pledge> pledges) {
        this.rewardID = rewardID;
        this.name = name;
        this.min = min;
        this.remain = remain;
        this.project = project;
        this.pledges = pledges;
    }

    public int getRewardID() {
        return rewardID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMin() {
        return min;
    }

    public void setMin(double min) {
        this.min = min;
    }

    public int getRemain() {
        return remain;
    }

    public void setRemain(int remain) {
        this.remain = remain;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public List<Pledge> getPledges() {
        return pledges;
    }

    public void setPledges(List<Pledge> pledges) {
        this.pledges = pledges;
    }

    public void decreaseRemain() {
        if (remain > 0) remain--;
    }

    public void incrementRejectedCount() {
        rejectedCount++;
    }

    
}
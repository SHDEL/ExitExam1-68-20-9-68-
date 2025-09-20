package PractiveMVC.PractiveMVC.entity;

import java.util.List;



public class User {
    private int userID;
    private String username;
    private String password;
    private List<Pledge> pledges;

    public User(){

    }
    
    public User(int userID, String username, String password, List<Pledge> pledges) {
        this.userID = userID;
        this.username = username;
        this.password = password;
        this.pledges = pledges;
    }

    public int getUserID() {
        return userID;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Pledge> getPledges() {
        return pledges;
    }

    public void setPledges(List<Pledge> pledges) {
        this.pledges = pledges;
    }

    
}

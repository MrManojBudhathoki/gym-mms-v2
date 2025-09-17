package edu.koi.mms.model;

public class Performance {
    private boolean achievedGoal;

    public Performance(boolean achievedGoal){ this.achievedGoal = achievedGoal; }
    public boolean isAchievedGoal(){ return achievedGoal; }
    public void setAchievedGoal(boolean achievedGoal){ this.achievedGoal = achievedGoal; }
}
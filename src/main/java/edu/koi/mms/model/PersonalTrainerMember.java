package edu.koi.mms.model;

public class PersonalTrainerMember extends Member {
    private double trainerFee;

    public PersonalTrainerMember(String id, String name, String email, double baseFee, double trainerFee) {
        super(id, name, email, baseFee);
        this.trainerFee = trainerFee;
    }

    public double getTrainerFee() { return trainerFee; }
    public void setTrainerFee(double trainerFee) { this.trainerFee = trainerFee; }

    @Override
    public double calculateFee() {
        double fee = getBaseFee() + trainerFee;
        if (getPerformance().isAchievedGoal()) fee *= 0.90;
        getFeeDetail().setAmount(fee);
        return fee;
    }
}
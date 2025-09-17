package edu.koi.mms.model;

public class RegularMember extends Member {
    public RegularMember(String id, String name, String email, double baseFee) {
        super(id, name, email, baseFee);
    }

    @Override
    public double calculateFee() {
        double fee = getBaseFee();
        if (getPerformance().isAchievedGoal()) fee *= 0.95;
        getFeeDetail().setAmount(fee);
        return fee;
    }
}
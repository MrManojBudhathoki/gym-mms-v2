package edu.koi.mms.model;

public abstract class Member {
    private String id;
    private String name;
    private String email;
    private double baseFee;
    private Performance performance;
    private FeeDetail feeDetail;

    protected Member(String id, String name, String email, double baseFee) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.baseFee = baseFee;
        this.performance = new Performance(false);
        this.feeDetail = new FeeDetail(baseFee, false);
    }

    public abstract double calculateFee();

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name){ this.name = name; }
    public String getEmail(){ return email; }
    public void setEmail(String email){ this.email = email; }
    public double getBaseFee(){ return baseFee; }
    public void setBaseFee(double baseFee){ this.baseFee = baseFee; }
    public Performance getPerformance(){ return performance; }
    public void setPerformance(Performance performance){ this.performance = performance; }
    public FeeDetail getFeeDetail(){ return feeDetail; }
    public void setFeeDetail(FeeDetail feeDetail){ this.feeDetail = feeDetail; }

    @Override
    public String toString(){
        return "%s (%s)".formatted(name, id);
    }
}
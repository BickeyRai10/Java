package cw;

import java.util.Date;

public class RegularMember extends GymMember {
    private String referralSource;
    private double paidAmount;
    private String plan; // Basic, Standard, Deluxe
    
    public RegularMember(String id, String name, String location, String phone, String email, 
                        String gender, Date dob, Date membershipStartDate, 
                        String referralSource, double paidAmount, String plan) {
        super(id, name, location, phone, email, gender, dob, membershipStartDate);
        this.referralSource = referralSource;
        this.paidAmount = paidAmount;
        this.plan = plan;
    }
    
    // Getters
    public String getReferralSource() { return referralSource; }
    public double getPaidAmount() { return paidAmount; }
    public String getPlan() { return plan; }
    
    @Override
    public String getMemberType() {
        return "Regular Member";
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Plan: " + plan + ", Paid: $" + paidAmount;
    }
}

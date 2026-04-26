package cw;

import java.util.Date;

public class PremiumMember extends GymMember {
    private String trainerName;
    private double discountAmount;
    
    public PremiumMember(String id, String name, String location, String phone, String email, 
                        String gender, Date dob, Date membershipStartDate, 
                        String trainerName, double discountAmount) {
        super(id, name, location, phone, email, gender, dob, membershipStartDate);
        this.trainerName = trainerName;
        this.discountAmount = discountAmount;
    }
    
    // Getters
    public String getTrainerName() { return trainerName; }
    public double getDiscountAmount() { return discountAmount; }
    
    @Override
    public String getMemberType() {
        return "Premium Member";
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Trainer: " + trainerName + 
               ", Discount: " + discountAmount + "%";
    }
}

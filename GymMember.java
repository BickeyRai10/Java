package cw;

import java.util.Date;

public abstract class GymMember {
    private String id;
    private String name;
    private String location;
    private String phone;
    private String email;
    private String gender;
    private Date dob;
    private Date membershipStartDate;
    private boolean activeStatus;

    public GymMember(String id, String name, String location, String phone, String email,
            String gender, Date dob, Date membershipStartDate) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.dob = dob;
        this.membershipStartDate = membershipStartDate;
        this.activeStatus = true;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public String getGender() {
        return gender;
    }

    public Date getDob() {
        return dob;
    }

    public Date getMembershipStartDate() {
        return membershipStartDate;
    }

    public boolean isActive() {
        return activeStatus;
    }

    public void activateMembership() {
        activeStatus = true;
    }

    public void deactivateMembership() {
        activeStatus = false;
    }

    public abstract String getMemberType();

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Type: " + getMemberType() +
                ", Status: " + (activeStatus ? "Active" : "Inactive");
    }
}
package cse213.finalexam_2311978_3;

import java.io.Serializable;
import java.time.LocalDate;

public class IUBSmartCard implements Serializable {
    final String userId, name, bloodGroup;
    private String userType;
    private LocalDate dateOfBirth, dateOfExpiry;
    private boolean isEmployee;

    public IUBSmartCard(String userId, String name, String bloodGroup, String userType, LocalDate dateOfBirth, LocalDate dateOfExpiry, boolean isEmployee) {
        this.userId = userId;
        this.name = name;
        this.bloodGroup = bloodGroup;
        this.userType = userType;
        this.dateOfBirth = dateOfBirth;
        this.dateOfExpiry = dateOfExpiry;
        this.isEmployee = isEmployee;
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public LocalDate getDateOfExpiry() {
        return dateOfExpiry;
    }

    public void setDateOfExpiry(LocalDate dateOfExpiry) {
        this.dateOfExpiry = dateOfExpiry;
    }

    public boolean isEmployee() {
        return isEmployee;
    }

    public void setEmployee(boolean employee) {
        isEmployee = employee;
    }

    @Override
    public String toString() {
        return "IUBSmartCard{" +
                "userId='" + userId + '\'' +
                ", name='" + name + '\'' +
                ", bloodGroup='" + bloodGroup + '\'' +
                ", userType='" + userType + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", dateOfExpiry=" + dateOfExpiry +
                ", isEmployee=" + isEmployee +
                '}';
    }

    public String getAttendanceRule() {
        if (userType.equals("Student")) {
            return userId + "can enter IUB anytime, need to tap separately for classroom/Gym/Lib.";
        } else if (userType.equals("Faculty")) {
            return userId + "can enter IUB anytime, adhere to their class/office schedule.";
        } else if (userType.equals("NonFaculty")) {
            return userId + "needs to enter IUB by 9 AM, late attendance applicable.";
        } else if (userType.equals("Trustee")) {
            return userId + "can enter IUB anytime, without any restriction.";
        }
        return "";
    }
}

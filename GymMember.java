/**
 * Root class for all the gym members.
 * Here are the basic details that every gym member will have.
 * Protected is used so that the classes that inherit GymMember can use them and
 * others couldnot access them directly.
 * 
 * @author Suranga Rai
 */
abstract class GymMember {
    protected int id;
    protected String name;
    protected String location;
    protected String phone;
    protected String email;
    protected String gender;
    protected String DOB;
    protected String membershipStartDate;
    protected int attendance;
    protected double loyaltyPoints;
    protected boolean activeStatus;

    /**
     * Constructor for GymMember class.
     * 
     * @param id                  includes the id of the gym member.
     * @param name                includes the name of the gym member.
     * @param location             includes the location of the gym member.
     * @param phone               includes the phone number of the gym member.
     * @param email               includes the email of the gym member.
     * @param gender              includes the gender of the gym member.
     * @param DOB                 includes the date of birth of the gym member.
     * @param membershipStartDate includes the membership start date of the gym
     *                            member.
     */
    public GymMember(int id, String name, String location, String phone, String email, String gender, String DOB,
    String membershipStartDate) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.DOB = DOB;
        this.membershipStartDate = membershipStartDate;
        this.attendance = 0;
        this.loyaltyPoints = 0.0;
        this.activeStatus = false;

    }

    /**
     * Accessor methods to get member's information.
     *
     * @return The member's ID.
     * @return The member's name.
     * @return The member's address.
     * @return The member's phone number.
     * @return The member's email.
     * @return The member's gender.
     * @return The member's date of birth.
     * @return The member's membership start date.
     * @return The member's attendance count.
     * @return The member's loyalty points.
     * @return True if the member is active, false otherwise.
     */
    public int getId() {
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

    public String getDOB() {
        return DOB;
    }

    public String getMembershipStartDate() {
        return membershipStartDate;
    }

    public int getAttendance() {
        return attendance;
    }

    public double getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public boolean getActiveStatus() {
        return activeStatus;
    }

    /**
     * Abstract method markAttendance() to mark a member's attendance.
     * This method must be implemented by any class that inherits from GymMember.
     */
    public abstract void markAttendance();

    /**
     * Methods that perform actions.
     * Activates the member's membership.
     * 
     * Deactivates the member's membership.
     * If the membership is not active, it prints a message.
     */
    public void activateMembership() {
        this.activeStatus = true;
    }

    public void deactivateMembership() {
        if (activeStatus) {
            this.activeStatus = false;

        } else {
            System.out.println("Membership not active, can't deactive.");
        }
    }

    /**
     * Resets the member's active status, attendance, and loyalty points.
     */
    public void resetMember() {
        activeStatus = false;
        attendance = 0;
        loyaltyPoints = 0.0;

    }

    /**
     * The method displayInfo() displays all the member's information.
     */
    public void displayInfo() {
        System.out.println("ID : " + id);
        System.out.println("Name : " + name);
        System.out.println("Location : " + location);
        System.out.println("Phone Number : " + phone);
        System.out.println("Email : " + email);
        System.out.println("Gender : " + gender);
        System.out.println("DOB : " + DOB);
        System.out.println("Membership Start Date : " + membershipStartDate);
        System.out.println("Attendance : " + attendance);
        System.out.println("Loyalty Points : " + loyaltyPoints);
        System.out.println("Active Status : " + activeStatus);
    }
}


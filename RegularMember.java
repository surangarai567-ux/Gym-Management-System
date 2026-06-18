
/**
 * Class for regular gym members.
 * Here are the details that Regular members have.
 * 
 * @author Suranga Rai
 */
public class RegularMember extends GymMember {
    // Attributes//
    private final int attendanceLimit;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;

    /**
     * Constructor for Regular Member Class
     *
     * @param id                  includes the id of the gym member.
     * @param name                includes the name of the gym member.
     * @param location            includes the location of the gym member.
     * @param phone               includes the phone number of the gym member.
     * @param email               includes the email of the gym member.
     * @param gender              includes the gender of the gym member.
     * @param DOB                 includes the date of birth of the gym member.
     * @param membershipStartDate includes the membership start date of the gym
     *                            member.
     * @param referralSource      includes how the member heard about the gym.
     */
    public RegularMember(int id, String name, String location, String phone, String email, String gender,
    String DOB, String membershipStartDate, String referralSource) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.isEligibleForUpgrade = false;
        this.attendanceLimit = 30;
        this.plan = "basic";
        this.price = 6500;
        this.removalReason = "";
        this.referralSource = referralSource;
    }

    /**
     * Accessor Methods to Get Information
     *
     * @return The attendance limit.
     * @return True if eligible, false otherwise.
     * @return The removal reason.
     * @return The referral source.
     * @return The plan.
     * @return The price.
     */
    public int getAttendanceLimit() {
        return attendanceLimit;
    }

    public boolean getIsEligibleForUpdate() {
        return isEligibleForUpgrade;
    }

    public String getRemovalReason() {
        return removalReason;
    }

    public String getReferralSource() {
        return referralSource;
    }

    public String getPlan() {
        return plan;
    }

    public double getPrice() {
        return price;
    }

    /**
     * Implementing the abstract method markAttendance() from GymMember.
     * This method records the attendance of Regular members.
     */
    @Override
    public void markAttendance() {
        if (activeStatus) {
            attendance++;
            loyaltyPoints += 5;
        }
    }

    /**
     * Getting plan prices using a switch statement.
     *
     * @param plan includes the plan name (e.g., "basic", "standard", "deluxe").
     * @return The price of the plan, or -1 if the plan is invalid.
     */
    public double getPlanPrice(String plan) {
        switch (plan.toLowerCase()) {
            case "basic":
                return 6500;
            case "standard":
                return 12500;
            case "deluxe":
                return 18500;
            default:
                return -1;
        }
    }

    /**
     * Allowing a member to upgrade their plan.
     *
     * @param newPlan includes the name of the new plan to upgrade to.
     * @return A message indicating the result of the upgrade attempt.
     */
    public String upgradePlan(String newPlan) {
        if (!activeStatus) {
            return "Membership is not active.";
        }
        if (attendance >= attendanceLimit) {
            isEligibleForUpgrade = true;
        }
        if (!isEligibleForUpgrade) {
            return "Not eligible for update.";
        }
        if (plan.equalsIgnoreCase(newPlan)) {
            return "You are already on this plan.";
        }

        double newPrice = getPlanPrice(newPlan);

        if (newPrice == -1) {
            return "Invalid plan selected.";
        }

        // Updating plan and price//
        plan = newPlan.toLowerCase();
        price = newPrice;
        return "Plan upgraded to " + plan + " with price " + price;
    }

    /**
     * Reseting a regular member's details.
     *
     * @param removalReason includes the reason for removing the member.
     */
    public void revertRegularMember(String removalReason) {
        super.resetMember();
        this.isEligibleForUpgrade = false;
        this.plan = "basic";
        this.price = 6500;
        this.removalReason = removalReason;
    }

    /**
     * The method displayInfo displays the regular member's information.
     */
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Plan: " + plan);
        System.out.println("Price: " + price);
        if (!removalReason.isEmpty()) {
            System.out.println("Removal Reason: " + removalReason);
        }
    }
}

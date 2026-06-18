/**
 * Class for premium gym members.
 * Here are extra details that only Premium members have.
 * 
 * @author Suranga Rai
 */
public class PremiumMember extends GymMember {
    // Attributes//
    private final double premiumCharge;
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;

    /**
     * Constructor for Premium Member Class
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
     * @param personalTrainer     includes the name of the personal trainer assigned
     *                            to the
     *                            member.
     */
    public PremiumMember(int id, String name, String location, String phone, String email, String gender,
    String DOB, String membershipStartDate, String personalTrainer) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.premiumCharge = 50000;
        this.personalTrainer = personalTrainer;
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
    }

    /**
     * Accessor Methods to Get Information
     *
     * @return The premium charge.
     * @return The personal trainer's name.
     * @return True if the member has paid in full, false otherwise.
     * @return The amount the member has paid.
     * @return The discount amount.
     */
    public double getPremiumCharge() {
        return premiumCharge;
    }

    public String getPersonalTrainer() {
        return personalTrainer;
    }

    public boolean getIsFullPayment() {
        return isFullPayment;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    /**
     * Implementing abstract method markAttendance() from GymMember.
     * This method records the attendance of the members that have come to gym.
     */
    @Override
    public void markAttendance() {
        if (activeStatus) {
            attendance++;
            loyaltyPoints += 5;
        }
    }

    /**
     * The method payDueAmount() handles members making payments towards their
     * Premium membership.
     *
     * @param amount includes the amount that the member is paying.
     * @return A message indicating the payment status and remaining amount.
     */
    public String payDueAmount(double amount) {
        if (isFullPayment) {
            return "Payment is already done.";
        }

        if (paidAmount > premiumCharge) {
            return "Paid amount is more than the premium charge.";
        }

        paidAmount += amount;

        if (paidAmount == premiumCharge) {
            isFullPayment = true;
        } else {
            isFullPayment = false;
        }

        double remainingAmount = premiumCharge - paidAmount;
        return "Payment received. Remaining amount: " + remainingAmount;
    }

    /**
     * The method calculateDiscount() figures out if the member gets a discount.
     *
     * @return A message indicating the discount status.
     */
    public String calculateDiscount() {
        if (isFullPayment) {
            discountAmount = premiumCharge * 0.10;
            return "Discount of " + discountAmount + " applied.";
        } else {
            return "Discount not available. Full payment is not done.";
        }
    }

    /**
     * The method revertPremiumMember() resets all of a Premium Member's details, as
     * if they were starting over.
     */
    public void revertPremiumMember() {
        super.resetMember();
        personalTrainer = "";
        isFullPayment = false;
        paidAmount = 0;
        discountAmount = 0;
    }

    /**
     * The method displayInfo() displays the Premium Member's information.
     */
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Personal Trainer: " + personalTrainer);
        System.out.println("Paid Amount: " + paidAmount);
        System.out.println("Full Payment Done: " + isFullPayment);
        System.out.println("Remaining Amount: " + (premiumCharge - paidAmount));
        if (isFullPayment) {
            System.out.println("Discount Amount: " + discountAmount);
        }
    }
}
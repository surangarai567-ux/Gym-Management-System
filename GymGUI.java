import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.io.FileReader;
import java.io.FileWriter;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;

/**
 * GymGUI class creates a graphical user interface for managing all the gym members.
 * It allows the user to add regular and premium members, activate and deactivate membership, mark attendance, revert members, display all gym members, and clear input fields.
 *  
 * @author Suranga Rai
 */

public class GymGUI {
    // Creating Arraylist to store all types of gym members//
    private ArrayList<GymMember> members = new ArrayList<>();

    /**
     * Constructor for GymGUI class.
     * It sets up the GUI components and their event listener.
     */
    public GymGUI() {
        // Creating the main frame //
        JFrame frame = new JFrame("Gym Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1200, 800);
        frame.setLayout(null);

        // Creating Labels for the input fields //
        JLabel idLabel = new JLabel("ID :");
        idLabel.setBounds(20, 30, 200, 30);
        frame.add(idLabel);

        JLabel nameLabel = new JLabel("Name :");
        nameLabel.setBounds(20, 70, 200, 30);
        frame.add(nameLabel);

        JLabel locationLabel = new JLabel("Location :");
        locationLabel.setBounds(20, 110, 200, 30);
        frame.add(locationLabel);

        JLabel phoneLabel = new JLabel("Phone :");
        phoneLabel.setBounds(20, 150, 200, 30);
        frame.add(phoneLabel);

        JLabel emailLabel = new JLabel("Email :");
        emailLabel.setBounds(20, 190, 200, 30);
        frame.add(emailLabel);

        JLabel DOBLabel = new JLabel("DOB :");
        DOBLabel.setBounds(20, 280, 200, 30);
        frame.add(DOBLabel);

        JLabel referralLabel = new JLabel("Referral Source :");
        referralLabel.setBounds(600, 30, 200, 30);
        frame.add(referralLabel);

        JLabel paidLabel = new JLabel("Paid Amount :");
        paidLabel.setBounds(600, 70, 200, 30);
        frame.add(paidLabel);

        JLabel removalLabel = new JLabel("Removal Reason :");
        removalLabel.setBounds(600, 110, 200, 30);
        frame.add(removalLabel);

        JLabel trainerLabel = new JLabel("Trainer's Name :");
        trainerLabel.setBounds(600, 150, 200, 30);
        frame.add(trainerLabel);

        JLabel startDateLabel = new JLabel("Membership Start Date :");
        startDateLabel.setBounds(600, 190, 200, 30);
        frame.add(startDateLabel);

        JLabel planLabel = new JLabel("Plan :");
        planLabel.setBounds(20, 320, 200, 30);
        frame.add(planLabel);

        JLabel regularLabel = new JLabel("Regular Plan Price :");
        regularLabel.setBounds(20, 360, 200, 30);
        frame.add(regularLabel);

        JLabel premiumLabel = new JLabel("Premium Plan Price :");
        premiumLabel.setBounds(20, 400, 200, 30);
        frame.add(premiumLabel);

        JLabel discountLabel = new JLabel("Discount :");
        discountLabel.setBounds(20, 440, 200, 30);
        frame.add(discountLabel);

        JLabel genderLabel = new JLabel("Gender :");
        genderLabel.setBounds(20, 240, 100, 30);
        frame.add(genderLabel);

        // Creating Radiobuttons for the gender selection //
        JRadioButton maleButton = new JRadioButton("Male");
        maleButton.setBounds(100, 240, 70, 30);
        frame.add(maleButton);
        JRadioButton femaleButton = new JRadioButton("Female");
        femaleButton.setBounds(170, 240, 80, 30);
        frame.add(femaleButton);
        JRadioButton othersButton = new JRadioButton("Others");
        othersButton.setBounds(250, 240, 90, 30);
        frame.add(othersButton);

        // Grouping the radio buttons for exclusive selection//
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleButton);
        genderGroup.add(femaleButton);
        genderGroup.add(othersButton);

        // Creating TextFields for the input //
        JTextField idField = new JTextField();
        idField.setBounds(150, 30, 200, 30);
        frame.add(idField);

        JTextField nameField = new JTextField();
        nameField.setBounds(150, 70, 200, 30);
        frame.add(nameField);

        JTextField locationField = new JTextField();
        locationField.setBounds(150, 110, 200, 30);
        frame.add(locationField);

        JTextField phoneField = new JTextField();
        phoneField.setBounds(150, 150, 200, 30);
        frame.add(phoneField);

        JTextField emailField = new JTextField();
        emailField.setBounds(150, 190, 200, 30);
        frame.add(emailField);

        JTextField referralField = new JTextField();
        referralField.setBounds(730, 30, 200, 30);
        frame.add(referralField);

        JTextField paidField = new JTextField();
        paidField.setBounds(730, 70, 200, 30);
        frame.add(paidField);

        JTextField removalField = new JTextField();
        removalField.setBounds(730, 110, 200, 30);
        frame.add(removalField);

        JTextField trainerField = new JTextField();
        trainerField.setBounds(730, 150, 200, 30);
        frame.add(trainerField);

        JTextField regularField = new JTextField();
        regularField.setBounds(150, 360, 200, 30);
        regularField.setEditable(false);
        regularField.setText("6500");
        frame.add(regularField);

        JTextField premiumField = new JTextField();
        premiumField.setBounds(150, 400, 200, 30);
        premiumField.setEditable(false);
        premiumField.setText("50000");
        frame.add(premiumField);

        JTextField discountField = new JTextField();
        discountField.setBounds(150, 440, 200, 30);
        discountField.setEditable(false);
        discountField.setText("0");
        frame.add(discountField);

        // Creating ComboBoxes for selecting the dates //
        String[] days = new String[31];
        for (int i = 0; i < 31; i++) {
            days[i] = Integer.toString(i + 1);
        }
        JComboBox<String> dayCombo = new JComboBox<>(days);
        dayCombo.setBounds(150, 280, 50, 25);
        frame.add(dayCombo);

        String[] months = {
                "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"
            };
        JComboBox<String> monthCombo = new JComboBox<>(months);
        monthCombo.setBounds(210, 280, 80, 25);
        frame.add(monthCombo);

        String[] years = new String[65];
        int startYear = 1960;
        for (int i = 0; i < years.length; i++) {
            years[i] = Integer.toString(startYear + i);
        }
        JComboBox<String> yearCombo = new JComboBox<>(years);
        yearCombo.setBounds(300, 280, 70, 25);
        frame.add(yearCombo);

        String[] day = new String[31];
        for (int i = 0; i < 31; i++) {
            day[i] = Integer.toString(i + 1);
        }
        JComboBox<String> dayBox = new JComboBox<>(day);
        dayBox.setBounds(800, 190, 50, 25);
        frame.add(dayBox);

        String[] month = {
                "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"
            };
        JComboBox<String> monthBox = new JComboBox<>(month);
        monthBox.setBounds(860, 190, 80, 25);
        frame.add(monthBox);

        String[] year = new String[66];
        int initialYear = 1960;
        for (int i = 0; i < year.length; i++) {
            year[i] = Integer.toString(initialYear + i);
        }
        JComboBox<String> yearBox = new JComboBox<>(year);
        yearBox.setBounds(950, 190, 70, 25);
        frame.add(yearBox);

        // Creating ComboBox for selecting plan //
        String[] planCombo = { "Basic", "Standard", "Deluxe" };
        JComboBox<String> box = new JComboBox<>(planCombo);
        box.setBounds(150, 320, 100, 30);
        frame.add(box);

        // Creating Buttons for actions //
        JButton addRegBtn = new JButton("Add Regular Member");
        addRegBtn.setBounds(600, 250, 200, 30);
        frame.add(addRegBtn);

        // Adding ActionListener for adding a regular member //
        addRegBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    try {
                        // Collecting data from the input fields //
                        String idText = idField.getText().trim();
                        String name = nameField.getText().trim();
                        String location =locationField.getText().trim();
                        String phone = phoneField.getText().trim();
                        String email = emailField.getText().trim();
                        String gender = maleButton.isSelected() ? "Male" : femaleButton.isSelected() ? "Female" : "Others";
                        String dob = yearCombo.getSelectedItem() + "-" + monthCombo.getSelectedItem() + "-"
                            + dayCombo.getSelectedItem();
                        String msDate = yearBox.getSelectedItem() + "-" + monthBox.getSelectedItem() + "-"
                            + dayBox.getSelectedItem();
                        String referral = referralField.getText().trim();

                        // Validating the input //
                        if (idText.isEmpty() || name.isEmpty() || location.isEmpty() || phone.isEmpty() ||
                        email.isEmpty() || referral.isEmpty() || gender == null) {
                            JOptionPane.showMessageDialog(frame, "Please fill in all required fields.");
                            return;
                        }

                        int id = Integer.parseInt(idText);

                        // Checking for duplicate ID //
                        for (GymMember m : members) {
                            if (m.getId() == id) {
                                // Using JOptionPane for displaying the value in pop-up//
                                JOptionPane.showMessageDialog(frame, "ID already exists.");
                                return;
                            }
                        }

                        // Creating and adding a new Regular Member //
                        RegularMember member = new RegularMember(id, name, location, phone, email, gender, dob, msDate,
                                referral);
                        members.add(member);

                        JOptionPane.showMessageDialog(frame, "Regular Member added.");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
                    }
                }
            });

        JButton addPremBtn = new JButton("Add Premium Member");
        addPremBtn.setBounds(850, 250, 200, 30);
        frame.add(addPremBtn);

        // Adding ActionListener for adding a premium member //
        addPremBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    try {
                        // Collecting data from the input fields //
                        String idText = idField.getText().trim();
                        String name = nameField.getText().trim();
                        String location = locationField.getText().trim();
                        String phone = phoneField.getText().trim();
                        String email = emailField.getText().trim();
                        String gender = maleButton.isSelected() ? "Male" : femaleButton.isSelected() ? "Female" : "Others";
                        String dob = yearCombo.getSelectedItem() + "-" + monthCombo.getSelectedItem() + "-"
                            + dayCombo.getSelectedItem();
                        String msDate = yearBox.getSelectedItem() + "-" + monthBox.getSelectedItem() + "-"
                            + dayBox.getSelectedItem();
                        String trainer = trainerField.getText().trim();

                        // Validating the input //
                        if (idText.isEmpty() || name.isEmpty() || location.isEmpty() || phone.isEmpty() ||
                        email.isEmpty() || trainer.isEmpty() || gender == null) {
                            // Using JOptionPane for displaying the value in pop-up//
                            JOptionPane.showMessageDialog(frame, "Please fill in all required fields.");
                            return;
                        }

                        int id = Integer.parseInt(idText);

                        // Check for duplicate ID
                        for (GymMember m : members) {
                            if (m.getId() == id) {
                                JOptionPane.showMessageDialog(frame, "ID already exists.");
                                return;
                            }
                        }

                        // Creating and adding a new Premium Member //
                        PremiumMember member = new PremiumMember(id, name, location, phone, email, gender, dob, msDate,
                                trainer);
                        members.add(member);

                        JOptionPane.showMessageDialog(frame, "Premium Member added.");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
                    }
                }
            });

        JButton activeBtn = new JButton("Activate Membership");
        activeBtn.setBounds(600, 290, 200, 30);
        frame.add(activeBtn);

        // Adding ActionListener for activating membership //
        activeBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    try {
                        // Getting member ID from the user input //
                        String input = JOptionPane.showInputDialog(frame, "Enter a Member ID:");

                        int id = Integer.parseInt(input.trim());
                        boolean found = false;

                        // Finding and activating the member //
                        for (GymMember member : members) {
                            if (member.getId() == id) {
                                member.activateMembership();
                                JOptionPane.showMessageDialog(frame, "Membership activated for ID: " + id);
                                found = true;
                                break;
                            }
                        }

                        if (!found) {
                            JOptionPane.showMessageDialog(frame, "Member with with ID " + id + " not found");
                        }

                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(frame, "Please enter a valid numeric Member ID.");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
                    }
                }
            });

        JButton deactiveBtn = new JButton("Deactivate Membership");
        deactiveBtn.setBounds(850, 290, 200, 30);
        frame.add(deactiveBtn);

        // Adding ActionListener for deactivating membership //
        deactiveBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                
                        // Getting member ID from the user input //
                        String input = JOptionPane.showInputDialog(frame, "Enter a Member ID:");

                        int id = Integer.parseInt(input.trim());
                        boolean found = false;

                        // Finding and deactivating the member //
                        for (GymMember member : members) {
                            if (member.getId() == id) {
                                member.activateMembership();
                                JOptionPane.showMessageDialog(frame, "Membership deactivated for ID: " + id);
                                found = true;
                                break;
                            }
                        }

                        if (!found) {
                            JOptionPane.showMessageDialog(frame, "Member with with ID " + id + " not found");
                        }

                    
                }
            });

        JButton markBtn = new JButton("Mark Attendance");
        markBtn.setBounds(600, 330, 200, 30);
        frame.add(markBtn);

        // Adding ActionListener for marking attendance //
        markBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    try {
                        // Getting member ID from the user input //
                        String input = JOptionPane.showInputDialog(frame, "Enter Member ID :");

                        if (input == null || input.trim().isEmpty()) {
                            JOptionPane.showMessageDialog(frame, "Member ID is required.");
                            return;
                        }

                        int id = Integer.parseInt(input.trim());
                        boolean found = false;

                        // Finding and marking attendance for the member //
                        for (GymMember member : members) {
                            if (member.getId() == id) {
                                if (member.getActiveStatus()) {
                                    member.markAttendance();
                                    JOptionPane.showMessageDialog(frame, "Attendance marked for ID: " + id);
                                } else {
                                    JOptionPane.showMessageDialog(frame, "Member is not active.");
                                }
                                found = true;
                                break;
                            }
                        }

                        if (!found) {
                            JOptionPane.showMessageDialog(frame, "Member ID not found.");
                        }

                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(frame, "Invalid ID. Please enter a numeric Member ID.");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
                    }
                }
            });

        JButton upgradePlanBtn = new JButton("Upgrade Plan");
        upgradePlanBtn.setBounds(600, 450, 200, 30);
        frame.add(upgradePlanBtn);
        //Adding ActionListener for upgrading plan //
        upgradePlanBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    try {
                        // Asking user to enter the member ID//
                        String inputId = JOptionPane.showInputDialog(frame, "Enter Member ID:");
                        if (inputId == null || inputId.trim().isEmpty()) {
                            JOptionPane.showMessageDialog(frame, "Member ID is required.");
                            return;
                        }

                        int id = Integer.parseInt(inputId.trim());
                        boolean found = false;

                        // Searching for the member by ID //
                        for (GymMember member : members) {
                            if (member.getId() == id) {
                                found = true;
                                // Only Regular Members can upgrade their plan //
                                if (member instanceof RegularMember) {
                                    RegularMember regular = (RegularMember) member;
                                    // Checking if member is active //
                                    if (!regular.getActiveStatus()) {
                                        JOptionPane.showMessageDialog(frame, "Member is not active. Cannot upgrade plan.");
                                        return;
                                    }
                                    // Requesting new plan input from user //
                                    String newPlan = JOptionPane.showInputDialog(frame, "Enter new plan (basic, standard, deluxe):");
                                    if (newPlan == null || newPlan.trim().isEmpty()) {
                                        JOptionPane.showMessageDialog(frame, "Plan name is required.");
                                        return;
                                    }

                                    String result = regular.upgradePlan(newPlan.trim());
                                    JOptionPane.showMessageDialog(frame, result);
                                } else {
                                    JOptionPane.showMessageDialog(frame, "Only Regular Members can upgrade plan.");
                                }

                                break;
                            }
                        }

                        if (!found) {
                            JOptionPane.showMessageDialog(frame, "Member ID not found.");
                        }

                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(frame, "Invalid input. Please enter numeric Member ID.");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
                    }
                }
            });

        JButton calculateDiscountBtn = new JButton("Calculate Discount");
        calculateDiscountBtn.setBounds(850, 450, 200, 30);
        frame.add(calculateDiscountBtn);
        //Adding ActionListener for calculating discount //
        calculateDiscountBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    try {
                        // Asking user to enter the member ID //
                        String inputId = JOptionPane.showInputDialog(frame, "Enter Member ID:");
                        if (inputId == null || inputId.trim().isEmpty()) {
                            JOptionPane.showMessageDialog(frame, "Member ID is required.");
                            return;
                        }

                        int id = Integer.parseInt(inputId.trim());
                        boolean found = false;
                        // Searching for the member by ID //
                        for (GymMember member : members) {
                            if (member.getId() == id) {
                                found = true;
                                // Only Premium Members can calculate discount //
                                if (member instanceof PremiumMember) {
                                    PremiumMember premium = (PremiumMember) member;
                                    String result = premium.calculateDiscount();
                                    JOptionPane.showMessageDialog(frame, result);
                                } else {
                                    JOptionPane.showMessageDialog(frame, "Only Premium Members can get discount.");
                                }

                                break;
                            }
                        }

                        if (!found) {
                            JOptionPane.showMessageDialog(frame, "Member ID not found.");
                        }

                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(frame, "Invalid input. Please enter a numeric Member ID.");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
                    }
                }
            });

        JButton revertBtn = new JButton("Revert Membership");
        revertBtn.setBounds(850, 330, 200, 30);
        frame.add(revertBtn);

        // Adding ActionListener for reverting membership //
        revertBtn.addActionListener(e -> {
                    // Showing options to select member type //
                    String[] options = { "Revert Regular Member", "Revert Premium Member" };
                    int choice = JOptionPane.showOptionDialog(
                            frame,
                            "Which type of member do you want to revert?",
                            "Select Member Type",
                            JOptionPane.DEFAULT_OPTION,
                            JOptionPane.QUESTION_MESSAGE,
                            null,
                            options,
                            options[0]);

                    if (choice == JOptionPane.CLOSED_OPTION) {
                        return; 
                    }

                    // Getting member ID from the user input //
                    String input = JOptionPane.showInputDialog(frame, "Enter Member ID to Revert:");
                    if (input == null || input.trim().isEmpty()) {
                        JOptionPane.showMessageDialog(frame, "Member ID is required.");
                        return;
                    }

                    try {
                        int id = Integer.parseInt(input.trim());
                        boolean found = false;

                        // Finding and reverting the member //
                        for (int i = 0; i < members.size(); i++) {
                            GymMember m = members.get(i);
                            if (m.getId() == id) {
                                if (choice == 0 && m instanceof RegularMember) {
                                    ((RegularMember) m).revertRegularMember("Removed via Revert");
                                    members.remove(i);
                                    JOptionPane.showMessageDialog(frame, "Regular Member reverted.");
                                    found = true;
                                    break;
                                } else if (choice == 1 && m instanceof PremiumMember) {
                                    ((PremiumMember) m).revertPremiumMember();
                                    members.remove(i);
                                    JOptionPane.showMessageDialog(frame, "Premium Member reverted.");
                                    found = true;
                                    break;
                                }
                            }
                        }

                        if (!found) {
                            JOptionPane.showMessageDialog(frame, "No matching member found for that ID.");
                        }

                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(frame, "Invalid ID format. Please enter a numeric ID.");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
                    }
            });

        JButton payDueBtn = new JButton("Pay Due Amount");
        payDueBtn.setBounds(750, 490, 200, 30);
        frame.add(payDueBtn);

        // Adding ActionListener for Pay Due Amount //
        payDueBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    try {
                        // Asking for Member ID
                        String inputId = JOptionPane.showInputDialog(frame, "Enter Member ID:");
                        if (inputId == null || inputId.trim().isEmpty()) {
                            JOptionPane.showMessageDialog(frame, "Member ID is required.");
                            return;
                        }

                        int id = Integer.parseInt(inputId.trim());

                        // Asking for amount to pay
                        String inputAmount = JOptionPane.showInputDialog(frame, "Enter amount to pay:");
                        if (inputAmount == null || inputAmount.trim().isEmpty()) {
                            JOptionPane.showMessageDialog(frame, "Payment amount is required.");
                            return;
                        }

                        double amount = Double.parseDouble(inputAmount.trim());
                        boolean found = false;

                        // Searching for the member in the list
                        for (GymMember member : members) {
                            if (member.getId() == id) {
                                found = true;

                                // Checking if member is a PremiumMember
                                if (member instanceof PremiumMember) {
                                    PremiumMember premium = (PremiumMember) member;

                                    // Calling the payDueAmount method and show the result
                                    String result = premium.payDueAmount(amount);
                                    JOptionPane.showMessageDialog(frame, result);
                                } else {
                                    JOptionPane.showMessageDialog(frame, "Only Premium Members can pay dues.");
                                }

                                break;
                            }
                        }

                        if (!found) {
                            JOptionPane.showMessageDialog(frame, "Member ID not found.");
                        }

                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(frame, "Invalid input. Please enter numeric values.");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
                    }
                }
            });

        JButton displayBtn = new JButton("Display Members");
        displayBtn.setBounds(600, 370, 200, 30);
        frame.add(displayBtn);

        // Adding ActionListener for displaying members //
        displayBtn.addActionListener(e -> {
                    // Creating a new frame for displaying members //
                    JFrame displayFrame = new JFrame("Gym Members Display");
                    displayFrame.setSize(800, 400);
                    displayFrame.setLocationRelativeTo(null);

                    // Creating a text area to show member information //
                    JTextArea textArea = new JTextArea();
                    textArea.setEditable(false);

                    // Collecting all member info //
                    if (members.isEmpty()) {
                        textArea.setText("No members found.");
                    } else {
                        for (GymMember member : members) {
                            textArea.append("ID: " + member.getId() + ", Name: " + member.getName() + ", Location: " + member.getLocation() + ", Phone Number: " + member.getPhone() + ", Email: "
                                + member.getEmail() + ", Type: " + (member instanceof RegularMember ? "Regular" : "Premium")
                                + ", Active: " + member.getActiveStatus() + ", Attendance: " + member.getAttendance() + "\n" + "\n");

                        }
                    }

                    // Adding text area inside a scroll pane //
                    JScrollPane scrollPane = new JScrollPane(textArea);
                    displayFrame.add(scrollPane);

                    // Showing the display frame //
                    displayFrame.setVisible(true);
            });

        JButton clearBtn = new JButton("Clear");
        clearBtn.setBounds(850, 370, 200, 30);
        frame.add(clearBtn);

        // Adding ActionListener for clearing input fields //
        clearBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // Clearing the input fields //
                    idField.setText("");
                    nameField.setText("");
                    locationField.setText("");
                    phoneField.setText("");
                    emailField.setText("");
                    referralField.setText("");
                    paidField.setText("");
                    removalField.setText("");
                    trainerField.setText("");
                    genderGroup.clearSelection();
                    dayCombo.setSelectedIndex(0);
                    monthCombo.setSelectedIndex(0);
                    yearCombo.setSelectedIndex(0);
                    dayBox.setSelectedIndex(0);
                    monthBox.setSelectedIndex(0);  
                    yearBox.setSelectedIndex(0);
                    box.setSelectedIndex(0);

                }
            });

        //load from file button
        JButton loadButton = new JButton("Load from File");
        loadButton.setBounds(600, 410, 200, 30);
        frame.add(loadButton);
        loadButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JFrame displayFrame = new JFrame("Gym Members");
                    displayFrame.setSize(600, 500);
                    displayFrame.setDefaultCloseOperation(
                        JFrame.DISPOSE_ON_CLOSE
                    );
                    displayFrame.setVisible(true);

                    JTextArea jtArea = new JTextArea();
                    jtArea.setEditable(false);
                    JScrollPane scrollPane = new JScrollPane(jtArea);
                    displayFrame.add(scrollPane);

                    try{
                        FileReader fr = new FileReader("MemberDetails.txt");
                        Scanner sc = new Scanner(fr);
                        while (sc.hasNextLine()) {
                            String line = sc.nextLine();
                            jtArea.append(line + "\n");
                            System.out.println(line);
                        }
                        
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frame, "Error loading file: " + ex.getMessage());
                    }
                }
            });

        JButton saveButton = new JButton("Save to File");
        saveButton.setBounds(850, 410, 200, 30);
        frame.add(saveButton);

        saveButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        FileWriter fw = new FileWriter("MemberDetails.txt");

                        fw.write("-".repeat(170) + "\n");

                        // Header with fixed width columns
                        String heading = String.format(
                                "| %-5s | %-15s | %-15s | %-15s | %-20s | %-20s | %-10s | %-15s | %-13s |\n",
                                "ID", "Name", "Location", "Phone", "Email", "Membership Start Date", "Attendance", "Loyalty Points", "Active"
                            );
                        fw.write(heading);
                        fw.write("-".repeat(170) + "\n");

                        for (GymMember member : members) {
                            fw.write(String.format(
                                    "| %-5s | %-15s | %-15s | %-15s | %-20s | %-20s | %-10d | %-15.1f | %-13s |\n",
                                    member.getId(),
                                    member.getName(),
                                    member.getLocation(),
                                    member.getPhone(),
                                    member.getEmail(),
                                    member.getMembershipStartDate(),
                                    member.getAttendance(),
                                    member.getLoyaltyPoints(),
                                    member.getActiveStatus() ? "Active" : "Inactive"
                                ));
                        }

                        fw.write("-".repeat(170) + "\n");
                        fw.close();
                        JOptionPane.showMessageDialog(frame, "Saved to file successfully!");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frame, "Error saving to file.");
                    }
                }
            });

        frame.setVisible(true);
    }

    /**
     * Main method to create an instance of GymGUI class.
     * 
     * @param args
     */
    public static void main(String[] args) {
        new GymGUI();
    }
}


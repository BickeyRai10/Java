package cw;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.text.SimpleDateFormat;
import java.util.Date;

public class GymGUI {
    private ArrayList<GymMember> members;
    private JFrame frame;
    
    // Text fields
    private JTextField idField, nameField, locationField, phoneField, emailField;
    private JComboBox<Integer> dobYearComboBox, dobMonthComboBox, dobDayComboBox;
    private JComboBox<Integer> msYearComboBox, msMonthComboBox, msDayComboBox;
    private JTextField referralSourceField, paidAmountField, removalReasonField, trainerNameField;
    private JTextField regularPlanPriceField, premiumPlanChargeField, discountAmountField;
    
    // Radio buttons for gender
    private JRadioButton maleRadio, femaleRadio, otherRadio;
    private ButtonGroup genderGroup;
    
    // Combo box for plan selection
    private JComboBox<String> planComboBox;
    
    // Buttons
    private JButton addRegularBtn, addPremiumBtn, activateBtn, deactivateBtn;
    private JButton markAttendanceBtn, revertRegularBtn, revertPremiumBtn, displayBtn, clearBtn;
    
    public GymGUI() {
        members = new ArrayList<>();
        initializeGUI();
    }
    
    private void initializeGUI() {
        frame = new JFrame("Gym Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 700);
        frame.setLayout(new BorderLayout());
        
        // Create form panel
        JPanel formPanel = createFormPanel();
        frame.add(formPanel, BorderLayout.CENTER);
        
        // Create button panel
        JPanel buttonPanel = createButtonPanel();
        frame.add(buttonPanel, BorderLayout.SOUTH);
        
        // Initialize non-editable fields
        regularPlanPriceField.setText("50.00");
        premiumPlanChargeField.setText("100.00");
        discountAmountField.setText("15.00");
        
        frame.setVisible(true);
    }
    
    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // ID
        formPanel.add(new JLabel("Member ID:"));
        idField = new JTextField();
        formPanel.add(idField);
        
        // Name
        formPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);
        
        // Location
        formPanel.add(new JLabel("Location:"));
        locationField = new JTextField();
        formPanel.add(locationField);
        
        // Phone
        formPanel.add(new JLabel("Phone:"));
        phoneField = new JTextField();
        formPanel.add(phoneField);
        
        // Email
        formPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        formPanel.add(emailField);
        
        // Gender (Radio buttons)
        formPanel.add(new JLabel("Gender:"));
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        maleRadio = new JRadioButton("Male");
        femaleRadio = new JRadioButton("Female");
        otherRadio = new JRadioButton("Other");
        genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        genderGroup.add(otherRadio);
        genderPanel.add(maleRadio);
        genderPanel.add(femaleRadio);
        genderPanel.add(otherRadio);
        formPanel.add(genderPanel);
        
        // Date of Birth
        formPanel.add(new JLabel("Date of Birth:"));
        JPanel dobPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        dobYearComboBox = new JComboBox<>(getYearRange());
        dobMonthComboBox = new JComboBox<>(getMonthRange());
        dobDayComboBox = new JComboBox<>(getDayRange());
        dobPanel.add(dobYearComboBox);
        dobPanel.add(new JLabel("/"));
        dobPanel.add(dobMonthComboBox);
        dobPanel.add(new JLabel("/"));
        dobPanel.add(dobDayComboBox);
        formPanel.add(dobPanel);
        
        // Membership Start Date
        formPanel.add(new JLabel("Membership Start Date:"));
        JPanel msPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        msYearComboBox = new JComboBox<>(getYearRange());
        msMonthComboBox = new JComboBox<>(getMonthRange());
        msDayComboBox = new JComboBox<>(getDayRange());
        msPanel.add(msYearComboBox);
        msPanel.add(new JLabel("/"));
        msPanel.add(msMonthComboBox);
        msPanel.add(new JLabel("/"));
        msPanel.add(msDayComboBox);
        formPanel.add(msPanel);
        
        // Referral Source
        formPanel.add(new JLabel("Referral Source (Regular Only):"));
        referralSourceField = new JTextField();
        formPanel.add(referralSourceField);
        
        // Paid Amount
        formPanel.add(new JLabel("Paid Amount (Regular Only):"));
        paidAmountField = new JTextField();
        formPanel.add(paidAmountField);
        
        // Plan Selection (Regular Only)
        formPanel.add(new JLabel("Plan (Regular Only):"));
        planComboBox = new JComboBox<>(new String[]{"Basic", "Standard", "Deluxe"});
        formPanel.add(planComboBox);
        
        // Trainer's Name (Premium Only)
        formPanel.add(new JLabel("Trainer's Name (Premium Only):"));
        trainerNameField = new JTextField();
        formPanel.add(trainerNameField);
        
        // Removal Reason
        formPanel.add(new JLabel("Removal Reason:"));
        removalReasonField = new JTextField();
        formPanel.add(removalReasonField);
        
        // Non-editable fields
        formPanel.add(new JLabel("Regular Plan Price:"));
        regularPlanPriceField = new JTextField();
        regularPlanPriceField.setEditable(false);
        formPanel.add(regularPlanPriceField);
        
        formPanel.add(new JLabel("Premium Plan Charge:"));
        premiumPlanChargeField = new JTextField();
        premiumPlanChargeField.setEditable(false);
        formPanel.add(premiumPlanChargeField);
        
        formPanel.add(new JLabel("Discount Amount (%):"));
        discountAmountField = new JTextField();
        discountAmountField.setEditable(false);
        formPanel.add(discountAmountField);
        
        return formPanel;
    }
    
    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new GridLayout(2, 5, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        addRegularBtn = new JButton("Add Regular Member");
        addRegularBtn.addActionListener(new AddRegularListener());
        buttonPanel.add(addRegularBtn);
        
        addPremiumBtn = new JButton("Add Premium Member");
        addPremiumBtn.addActionListener(new AddPremiumListener());
        buttonPanel.add(addPremiumBtn);
        
        activateBtn = new JButton("Activate Membership");
        activateBtn.addActionListener(new ActivateListener());
        buttonPanel.add(activateBtn);
        
        deactivateBtn = new JButton("Deactivate Membership");
        deactivateBtn.addActionListener(new DeactivateListener());
        buttonPanel.add(deactivateBtn);
        
        markAttendanceBtn = new JButton("Mark Attendance");
        markAttendanceBtn.addActionListener(new MarkAttendanceListener());
        buttonPanel.add(markAttendanceBtn);
        
        revertRegularBtn = new JButton("Revert Regular");
        revertRegularBtn.addActionListener(new RevertRegularListener());
        buttonPanel.add(revertRegularBtn);
        
        revertPremiumBtn = new JButton("Revert Premium");
        revertPremiumBtn.addActionListener(new RevertPremiumListener());
        buttonPanel.add(revertPremiumBtn);
        
        displayBtn = new JButton("Display All");
        displayBtn.addActionListener(new DisplayListener());
        buttonPanel.add(displayBtn);
        
        clearBtn = new JButton("Clear Form");
        clearBtn.addActionListener(new ClearListener());
        buttonPanel.add(clearBtn);
        
        return buttonPanel;
    }
    
    private Integer[] getYearRange() {
        Integer[] years = new Integer[50];
        int currentYear = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR);
        for (int i = 0; i < years.length; i++) {
            years[i] = currentYear - i;
        }
        return years;
    }
    
    private Integer[] getMonthRange() {
        Integer[] months = new Integer[12];
        for (int i = 0; i < months.length; i++) {
            months[i] = i + 1;
        }
        return months;
    }
    
    private Integer[] getDayRange() {
        Integer[] days = new Integer[31];
        for (int i = 0; i < days.length; i++) {
            days[i] = i + 1;
        }
        return days;
    }
    
    private Date getDateFromComboBoxes(JComboBox<Integer> year, JComboBox<Integer> month, JComboBox<Integer> day) {
        try {
            int y = (int) year.getSelectedItem();
            int m = (int) month.getSelectedItem() - 1; // Month is 0-based in Date
            int d = (int) day.getSelectedItem();
            
            // Simple validation for day/month combinations
            if ((m == 1 && d > 28) || // February
                ((m == 3 || m == 5 || m == 8 || m == 10) && d > 30)) { // April, June, September, November
                throw new IllegalArgumentException("Invalid date combination");
            }
            
            return new Date(y - 1900, m, d); // Date constructor uses year-1900
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Invalid date: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
    
    private String getSelectedGender() {
        if (maleRadio.isSelected()) return "Male";
        if (femaleRadio.isSelected()) return "Female";
        if (otherRadio.isSelected()) return "Other";
        return "";
    }
    
    // Action Listeners
    private class AddRegularListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                // Validate inputs
                if (idField.getText().isEmpty() || nameField.getText().isEmpty()) {
                    throw new IllegalArgumentException("ID and Name are required");
                }
                
                // Check for duplicate ID
                for (GymMember member : members) {
                    if (member.getId().equals(idField.getText())) {
                        throw new IllegalArgumentException("Member ID already exists");
                    }
                }
                
                // Get dates
                Date dob = getDateFromComboBoxes(dobYearComboBox, dobMonthComboBox, dobDayComboBox);
                Date msDate = getDateFromComboBoxes(msYearComboBox, msMonthComboBox, msDayComboBox);
                if (dob == null || msDate == null) return;
                
                // Get paid amount
                double paidAmount = 0.0;
                try {
                    paidAmount = Double.parseDouble(paidAmountField.getText());
                } catch (NumberFormatException ex) {
                    throw new IllegalArgumentException("Paid Amount must be a number");
                }
                
                // Create new regular member
                RegularMember member = new RegularMember(
                    idField.getText(),
                    nameField.getText(),
                    locationField.getText(),
                    phoneField.getText(),
                    emailField.getText(),
                    getSelectedGender(),
                    dob,
                    msDate,
                    referralSourceField.getText(),
                    paidAmount,
                    (String) planComboBox.getSelectedItem()
                );
                
                members.add(member);
                JOptionPane.showMessageDialog(frame, "Regular member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private class AddPremiumListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                // Validate inputs
                if (idField.getText().isEmpty() || nameField.getText().isEmpty()) {
                    throw new IllegalArgumentException("ID and Name are required");
                }
                
                // Check for duplicate ID
                for (GymMember member : members) {
                    if (member.getId().equals(idField.getText())) {
                        throw new IllegalArgumentException("Member ID already exists");
                    }
                }
                
                // Get dates
                Date dob = getDateFromComboBoxes(dobYearComboBox, dobMonthComboBox, dobDayComboBox);
                Date msDate = getDateFromComboBoxes(msYearComboBox, msMonthComboBox, msDayComboBox);
                if (dob == null || msDate == null) return;
                
                // Get discount amount
                double discountAmount = 0.0;
                try {
                    discountAmount = Double.parseDouble(discountAmountField.getText());
                } catch (NumberFormatException ex) {
                    throw new IllegalArgumentException("Discount Amount must be a number");
                }
                
                // Create new premium member
                PremiumMember member = new PremiumMember(
                    idField.getText(),
                    nameField.getText(),
                    locationField.getText(),
                    phoneField.getText(),
                    emailField.getText(),
                    getSelectedGender(),
                    dob,
                    msDate,
                    trainerNameField.getText(),
                    discountAmount
                );
                
                members.add(member);
                JOptionPane.showMessageDialog(frame, "Premium member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private class ActivateListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (idField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter Member ID", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            for (GymMember member : members) {
                if (member.getId().equals(idField.getText())) {
                    member.activateMembership();
                    JOptionPane.showMessageDialog(frame, "Membership activated for " + member.getName(), "Success", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
            }
            
            JOptionPane.showMessageDialog(frame, "Member ID not found", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private class DeactivateListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (idField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter Member ID", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            for (GymMember member : members) {
                if (member.getId().equals(idField.getText())) {
                    member.deactivateMembership();
                    JOptionPane.showMessageDialog(frame, "Membership deactivated for " + member.getName(), "Success", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
            }
            
            JOptionPane.showMessageDialog(frame, "Member ID not found", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private class MarkAttendanceListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (idField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter Member ID", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            for (GymMember member : members) {
                if (member.getId().equals(idField.getText())) {
                    if (member.isActive()) {
                        JOptionPane.showMessageDialog(frame, "Attendance marked for " + member.getName(), "Success", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Cannot mark attendance - membership is inactive", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                    return;
                }
            }
            
            JOptionPane.showMessageDialog(frame, "Member ID not found", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private class RevertRegularListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (idField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter Member ID", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            for (int i = 0; i < members.size(); i++) {
                GymMember member = members.get(i);
                if (member.getId().equals(idField.getText()) && member instanceof RegularMember) {
                    members.remove(i);
                    JOptionPane.showMessageDialog(frame, "Regular member " + member.getName() + " removed", "Success", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
            }
            
            JOptionPane.showMessageDialog(frame, "Regular Member ID not found", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private class RevertPremiumListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (idField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter Member ID", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            for (int i = 0; i < members.size(); i++) {
                GymMember member = members.get(i);
                if (member.getId().equals(idField.getText()) && member instanceof PremiumMember) {
                    members.remove(i);
                    JOptionPane.showMessageDialog(frame, "Premium member " + member.getName() + " removed", "Success", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
            }
            
            JOptionPane.showMessageDialog(frame, "Premium Member ID not found", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private class DisplayListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (members.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No members to display", "Information", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            
            JFrame displayFrame = new JFrame("All Members");
            displayFrame.setSize(600, 400);
            
            JTextArea textArea = new JTextArea();
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);
            
            StringBuilder sb = new StringBuilder();
            for (GymMember member : members) {
                sb.append(member.toString()).append("\n\n");
            }
            textArea.setText(sb.toString());
            
            displayFrame.add(scrollPane);
            displayFrame.setVisible(true);
        }
    }
    
    private class ClearListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            idField.setText("");
            nameField.setText("");
            locationField.setText("");
            phoneField.setText("");
            emailField.setText("");
            genderGroup.clearSelection();
            dobYearComboBox.setSelectedIndex(0);
            dobMonthComboBox.setSelectedIndex(0);
            dobDayComboBox.setSelectedIndex(0);
            msYearComboBox.setSelectedIndex(0);
            msMonthComboBox.setSelectedIndex(0);
            msDayComboBox.setSelectedIndex(0);
            referralSourceField.setText("");
            paidAmountField.setText("");
            trainerNameField.setText("");
            removalReasonField.setText("");
            planComboBox.setSelectedIndex(0);
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GymGUI());
    }
}
    
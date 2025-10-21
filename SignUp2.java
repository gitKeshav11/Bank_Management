package Bank_Management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SignUp2 extends JFrame implements ActionListener {

    JComboBox religionBox, categoryBox, incomeBox, educationBox, occupationBox;
    JTextField panField, aadharField;
    JRadioButton seniorYes, seniorNo, existingYes, existingNo;
    ButtonGroup seniorGroup, existingGroup;
    JButton next;
    String formNo;

    // Constructor with form number from SignUp Page 1
    SignUp2(String formNo) {
        this.formNo = formNo;

        setTitle("New Account Application Form - Page 2");

        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        // Heading
        JLabel additionalDetails = new JLabel("Page 2: Additional Details");
        additionalDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        additionalDetails.setBounds(290, 40, 400, 30);
        add(additionalDetails);

        // Religion
        JLabel religion = new JLabel("Religion:");
        religion.setFont(new Font("Raleway", Font.BOLD, 20));
        religion.setBounds(100, 100, 200, 30);
        add(religion);

        String[] valReligion = {"Hindu", "Muslim", "Sikh", "Christian", "Other"};
        religionBox = new JComboBox(valReligion);
        religionBox.setBounds(300, 100, 400, 30);
        religionBox.setBackground(Color.WHITE);
        add(religionBox);

        // Category
        JLabel category = new JLabel("Category:");
        category.setFont(new Font("Raleway", Font.BOLD, 20));
        category.setBounds(100, 150, 200, 30);
        add(category);

        String[] valCategory = {"General", "OBC", "SC", "ST", "Other"};
        categoryBox = new JComboBox(valCategory);
        categoryBox.setBounds(300, 150, 400, 30);
        categoryBox.setBackground(Color.WHITE);
        add(categoryBox);

        // Income
        JLabel income = new JLabel("Income:");
        income.setFont(new Font("Raleway", Font.BOLD, 20));
        income.setBounds(100, 200, 200, 30);
        add(income);

        String[] valIncome = {"Null", "<1,50,000", "<2,50,000", "<5,00,000", "Above 5,00,000"};
        incomeBox = new JComboBox<>(valIncome);
        incomeBox.setBounds(300, 200, 400, 30);
        incomeBox.setBackground(Color.WHITE);
        add(incomeBox);

        // Education
        JLabel education = new JLabel("Educational:");
        education.setFont(new Font("Raleway", Font.BOLD, 20));
        education.setBounds(100, 250, 200, 30);
        add(education);

        JLabel qualification = new JLabel("Qualification:");
        qualification.setFont(new Font("Raleway", Font.BOLD, 20));
        qualification.setBounds(100, 280, 200, 30);
        add(qualification);

        String[] valEducation = {"Non-Graduate", "Graduate", "Post-Graduate", "Doctorate", "Other"};
        educationBox = new JComboBox<>(valEducation);
        educationBox.setBounds(300, 265, 400, 30);
        educationBox.setBackground(Color.WHITE);
        add(educationBox);

        // Occupation
        JLabel occupation = new JLabel("Occupation:");
        occupation.setFont(new Font("Raleway", Font.BOLD, 20));
        occupation.setBounds(100, 330, 200, 30);
        add(occupation);

        String[] valOccupation = {"Salaried", "Self-Employed", "Business", "Student", "Retired", "Other"};
        occupationBox = new JComboBox<>(valOccupation);
        occupationBox.setBounds(300, 330, 400, 30);
        occupationBox.setBackground(Color.WHITE);
        add(occupationBox);

        // PAN
        JLabel pan = new JLabel("PAN Number:");
        pan.setFont(new Font("Raleway", Font.BOLD, 20));
        pan.setBounds(100, 380, 200, 30);
        add(pan);

        panField = new JTextField();
        panField.setFont(new Font("Arial", Font.PLAIN, 14));
        panField.setBounds(300, 380, 400, 30);
        add(panField);

        // Aadhar
        JLabel aadhar = new JLabel("Aadhar Number:");
        aadhar.setFont(new Font("Raleway", Font.BOLD, 20));
        aadhar.setBounds(100, 430, 200, 30);
        add(aadhar);

        aadharField = new JTextField();
        aadharField.setFont(new Font("Arial", Font.PLAIN, 14));
        aadharField.setBounds(300, 430, 400, 30);
        add(aadharField);

        // Senior Citizen
        JLabel senior = new JLabel("Senior Citizen:");
        senior.setFont(new Font("Raleway", Font.BOLD, 20));
        senior.setBounds(100, 480, 200, 30);
        add(senior);

        seniorYes = new JRadioButton("Yes");
        seniorYes.setBounds(300, 480, 100, 30);
        seniorYes.setBackground(Color.WHITE);
        add(seniorYes);

        seniorNo = new JRadioButton("No");
        seniorNo.setBounds(400, 480, 100, 30);
        seniorNo.setBackground(Color.WHITE);
        add(seniorNo);

        seniorGroup = new ButtonGroup();
        seniorGroup.add(seniorYes);
        seniorGroup.add(seniorNo);

        // Existing Account
        JLabel existing = new JLabel("Existing Account:");
        existing.setFont(new Font("Raleway", Font.BOLD, 20));
        existing.setBounds(100, 530, 200, 30);
        add(existing);

        existingYes = new JRadioButton("Yes");
        existingYes.setBounds(300, 530, 100, 30);
        existingYes.setBackground(Color.WHITE);
        add(existingYes);

        existingNo = new JRadioButton("No");
        existingNo.setBounds(400, 530, 100, 30);
        existingNo.setBackground(Color.WHITE);
        add(existingNo);

        existingGroup = new ButtonGroup();
        existingGroup.add(existingYes);
        existingGroup.add(existingNo);

        // Next Button
        next = new JButton("Next");
        next.setFont(new Font("Raleway", Font.BOLD, 16));
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setBounds(600, 600, 100, 30);
        next.addActionListener(this);
        add(next);

        setSize(850, 700);
        setLocation(350, 10);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String religion = (String) religionBox.getSelectedItem();
        String category = (String) categoryBox.getSelectedItem();
        String income = (String) incomeBox.getSelectedItem();
        String education = (String) educationBox.getSelectedItem();
        String occupation = (String) occupationBox.getSelectedItem();

        String pan = panField.getText();
        String aadhar = aadharField.getText();

        String seniorCitizen = null;
        if (seniorYes.isSelected()) {
            seniorCitizen = "Yes";
        } else if (seniorNo.isSelected()) {
            seniorCitizen = "No";
        }

        String existingAccount = null;
        if (existingYes.isSelected()) {
            existingAccount = "Yes";
        } else if (existingNo.isSelected()) {
            existingAccount = "No";
        }

        /*try {
            // Validation
            if (aadhar.equals("") || pan.equals("")) {
                JOptionPane.showMessageDialog(null, "Aadhar and PAN are required");
            } else {
                Conn c = new Conn();
                String query = "INSERT INTO signup2 (formno, religion, category, income, education, occupation, pan, aadhar, seniorcitizen, existingaccount) " +
                        "VALUES ('" + formNo + "', '" + religion + "', '" + category + "', '" + income + "', '" + education + "', '" + occupation + "', '" + pan + "', '" + aadhar + "', '" + seniorCitizen + "', '" + existingAccount + "')";
                c.s.executeUpdate(query);

                //SignUp3
                setVisible(false);
                new SignUp3(formNo).setVisible(true);
            }
        } catch (Exception e) {
            System.out.println(e);
        }*/

        try {
            if (pan.equals("") || aadhar.equals("") || seniorCitizen == null || existingAccount == null) {
                JOptionPane.showMessageDialog(null, "All fields are required");
            } else {
                Conn c = new Conn();
                String query = "INSERT INTO signup2(formno, religion, category, income, education, occupation, pan, aadhar, seniorcitizen, existingaccount) " +
                        "VALUES('" + formNo + "','" + religion + "','" + category + "','" + income + "','" + education + "','" + occupation + "','" + pan + "','" + aadhar + "','" + seniorCitizen + "','" + existingAccount + "')";
                c.s.executeUpdate(query);

                // next page
                setVisible(false);
                new SignUp3(formNo).setVisible(true);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }

    }

    public static void main(String[] args)
    {
        new SignUp2("");
    }
}
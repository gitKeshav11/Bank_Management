package Bank_Management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;  // for java.sql.Date, PreparedStatement
import java.util.Date;

public class Deposit extends JFrame implements ActionListener {

    JTextField amountField;
    JButton depositBtn, backBtn;
    String pin;

    Deposit(String pinNumber) {
        this.pin = pinNumber;
        setLayout(null);

        // Background image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Bank_Management/icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_SMOOTH);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(0, 0, 900, 900);
        add(image);

        // Label text
        JLabel text = new JLabel("Enter the amount you want to deposit");
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setBounds(170, 300, 400, 20);
        image.add(text);

        // Amount text field
        amountField = new JTextField();
        amountField.setFont(new Font("Raleway", Font.BOLD, 20));
        amountField.setBounds(170, 350, 320, 30);
        image.add(amountField);

        // Deposit button
        depositBtn = new JButton("Deposit");
        depositBtn.setBounds(170, 400, 150, 30);
        depositBtn.addActionListener(this);
        image.add(depositBtn);

        // Back button
        backBtn = new JButton("Back");
        backBtn.setBounds(340, 400, 150, 30);
        backBtn.addActionListener(this);
        image.add(backBtn);

        // Frame setup
        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == depositBtn) {
            String number = amountField.getText().trim();

            if (number.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter the amount you want to deposit");
                return;
            }

            try {
                double depositAmount = Double.parseDouble(number);
                if (depositAmount <= 0) {
                    JOptionPane.showMessageDialog(null, "Please enter an amount greater than 0");
                    return;
                }

                // ✅ Database insertion (PreparedStatement = safe)
                Conn conn = new Conn();
                String query = "INSERT INTO bank (pin, date, type, amount) VALUES (?, NOW(), ?, ?)";
                PreparedStatement ps = conn.c.prepareStatement(query);
                ps.setString(1, pin);
                ps.setString(2, "Deposit");
                ps.setDouble(3, depositAmount);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(null, "Rs " + depositAmount + " Deposited Successfully");
                setVisible(false);
                new Transactions(pin).setVisible(true);

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Please enter a valid numeric amount");
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }

        } else if (ae.getSource() == backBtn) {
            setVisible(false);
            new Transactions(pin).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Deposit("1234").setVisible(true);
    }
}

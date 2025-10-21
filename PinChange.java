package Bank_Management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class PinChange extends JFrame implements ActionListener {

    JPasswordField newPinText, rePinText;
    JButton changeBtn, backBtn;
    String currentPin;

    // Constructor
    public PinChange(String currentPin) {
        this.currentPin = currentPin;

        setLayout(null);

        JLabel title = new JLabel("CHANGE YOUR PIN");
        title.setFont(new Font("Raleway", Font.BOLD, 25));
        title.setBounds(220, 80, 400, 40);
        add(title);

        JLabel newPinLabel = new JLabel("Enter New PIN:");
        newPinLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        newPinLabel.setBounds(150, 180, 200, 30);
        add(newPinLabel);

        newPinText = new JPasswordField();
        newPinText.setFont(new Font("Raleway", Font.PLAIN, 18));
        newPinText.setBounds(330, 180, 180, 30);
        add(newPinText);

        JLabel rePinLabel = new JLabel("Re-enter New PIN:");
        rePinLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        rePinLabel.setBounds(150, 240, 200, 30);
        add(rePinLabel);

        rePinText = new JPasswordField();
        rePinText.setFont(new Font("Raleway", Font.PLAIN, 18));
        rePinText.setBounds(330, 240, 180, 30);
        add(rePinText);

        changeBtn = new JButton("CHANGE");
        changeBtn.setFont(new Font("Raleway", Font.BOLD, 16));
        changeBtn.setBounds(250, 320, 120, 35);
        changeBtn.addActionListener(this);
        add(changeBtn);

        backBtn = new JButton("BACK");
        backBtn.setFont(new Font("Raleway", Font.BOLD, 16));
        backBtn.setBounds(400, 320, 100, 35);
        backBtn.addActionListener(this);
        add(backBtn);

        getContentPane().setBackground(Color.WHITE);
        setSize(700, 500);
        setLocation(350, 200);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == changeBtn) {
            String npin = newPinText.getText();
            String rpin = rePinText.getText();

            if (!npin.equals(rpin)) {
                JOptionPane.showMessageDialog(null, "Entered PINs do not match!");
                return;
            }

            if (npin.equals("") || rpin.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter both fields!");
                return;
            }

            try {
                Conn conn = new Conn();

                // ✅ Update PIN in all related tables
                String q1 = "UPDATE login SET pin = ? WHERE pin = ?";
                String q2 = "UPDATE signup3 SET pin = ? WHERE pin = ?";
                String q3 = "UPDATE bank SET pin = ? WHERE pin = ?";

                PreparedStatement ps1 = conn.c.prepareStatement(q1);
                PreparedStatement ps2 = conn.c.prepareStatement(q2);
                PreparedStatement ps3 = conn.c.prepareStatement(q3);

                ps1.setString(1, npin);
                ps1.setString(2, currentPin);
                ps2.setString(1, npin);
                ps2.setString(2, currentPin);
                ps3.setString(1, npin);
                ps3.setString(2, currentPin);

                int rows1 = ps1.executeUpdate();
                int rows2 = ps2.executeUpdate();
                int rows3 = ps3.executeUpdate();

                if (rows1 > 0 || rows2 > 0 || rows3 > 0) {
                    JOptionPane.showMessageDialog(null, "PIN changed successfully!");
                    setVisible(false);
                    new Transactions(npin).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "No record found with current PIN!");
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
                e.printStackTrace();
            }

        } else if (ae.getSource() == backBtn) {
            setVisible(false);
            new Transactions(currentPin).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new PinChange("1234").setVisible(true);
    }
}

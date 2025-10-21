package Bank_Management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;


public class FastCash extends JFrame implements ActionListener {

    JButton Hundred, Twohundred, FiveHundred, OneThousand, TwoThousand, FiveThousand, Back;
    String pinNumber;

    FastCash(String pinNumber) {
        this.pinNumber = pinNumber;
        setLayout(null);

        // Background image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Bank_Management/icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_SMOOTH);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(0, 0, 900, 900);
        add(image);

        // Heading
        JLabel text = new JLabel("Select Withdrawal Amount");
        text.setBounds(210, 300, 700, 35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);

        // Buttons
        Hundred = new JButton("Rs. 100");
        Hundred.setBounds(170, 415, 150, 30);
        Hundred.addActionListener(this);
        image.add(Hundred);

        Twohundred = new JButton("Rs. 200");
        Twohundred.setBounds(355, 415, 150, 30);
        Twohundred.addActionListener(this);
        image.add(Twohundred);

        FiveHundred = new JButton("Rs. 500");
        FiveHundred.setBounds(170, 450, 150, 30);
        FiveHundred.addActionListener(this);
        image.add(FiveHundred);

        OneThousand = new JButton("Rs. 1000");
        OneThousand.setBounds(355, 450, 150, 30);
        OneThousand.addActionListener(this);
        image.add(OneThousand);

        TwoThousand = new JButton("Rs. 2000");
        TwoThousand.setBounds(170, 485, 150, 30);
        TwoThousand.addActionListener(this);
        image.add(TwoThousand);

        FiveThousand = new JButton("Rs. 5000");
        FiveThousand.setBounds(355, 485, 150, 30);
        FiveThousand.addActionListener(this);
        image.add(FiveThousand);

        Back = new JButton("Back");
        Back.setBounds(355, 520, 150, 30);
        Back.addActionListener(this);
        image.add(Back);

        // Frame settings
        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == Back) {
            setVisible(false);
            new Transactions(pinNumber).setVisible(true);
        } else {
            // Extract amount value (remove "Rs. ")
            String amountText = ((JButton) ae.getSource()).getText().substring(4).trim();
            double amount = Double.parseDouble(amountText);

            try {
                Conn conn = new Conn();

                // ✅ Step 1: Calculate current balance
                double balance = 0;
                String query = "SELECT type, amount FROM bank WHERE pin = ?";
                PreparedStatement ps = conn.c.prepareStatement(query);
                ps.setString(1, pinNumber);
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    if (rs.getString("type").equalsIgnoreCase("Deposit")) {
                        balance += rs.getDouble("amount");
                    } else if (rs.getString("type").equalsIgnoreCase("Withdraw")) {
                        balance -= rs.getDouble("amount");
                    }
                }

                // ✅ Step 2: Check sufficient balance
                if (balance < amount) {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance!");
                    return;
                }

                // ✅ Step 3: Withdraw amount (insert transaction)
                String insertQuery = "INSERT INTO bank (pin, date, type, amount) VALUES (?, NOW(), ?, ?)";
                PreparedStatement ps2 = conn.c.prepareStatement(insertQuery);
                ps2.setString(1, pinNumber);
                ps2.setString(2, "Withdraw");
                ps2.setDouble(3, amount);
                ps2.executeUpdate();

                JOptionPane.showMessageDialog(null, "Rs. " + amount + " Debited Successfully!");
                setVisible(false);
                new Transactions(pinNumber).setVisible(true);

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        new FastCash("1234").setVisible(true);
    }
}

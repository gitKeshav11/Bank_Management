package Bank_Management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BalanceEnquiry extends JFrame implements ActionListener {

    JButton backBtn;
    JLabel balanceLabel;
    String pinNumber;

    public BalanceEnquiry(String pinNumber) {
        this.pinNumber = pinNumber;

        setLayout(null);

        JLabel title = new JLabel("ACCOUNT BALANCE");
        title.setFont(new Font("Raleway", Font.BOLD, 25));
        title.setBounds(220, 80, 300, 40);
        add(title);

        balanceLabel = new JLabel();
        balanceLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        balanceLabel.setBounds(220, 160, 400, 40);
        add(balanceLabel);

        backBtn = new JButton("BACK");
        backBtn.setFont(new Font("Raleway", Font.BOLD, 16));
        backBtn.setBounds(280, 250, 120, 35);
        backBtn.addActionListener(this);
        add(backBtn);

        getContentPane().setBackground(Color.WHITE);

        setSize(700, 450);
        setLocation(400, 200);
        setVisible(true);

        showBalance(); // display balance automatically on open
    }

    // 💰 Method to calculate total balance
    private void showBalance() {
        double balance = 0;
        try {
            Conn conn = new Conn();

            // Retrieve all transactions for the entered PIN
            String query = "SELECT * FROM bank WHERE pin = ?";
            PreparedStatement ps = conn.c.prepareStatement(query);
            ps.setString(1, pinNumber);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String type = rs.getString("type");
                double amount = rs.getDouble("amount");

                if (type.equalsIgnoreCase("Deposit")) {
                    balance += amount;
                } else if (type.equalsIgnoreCase("Withdraw")) {
                    balance -= amount;
                }
            }

            balanceLabel.setText("Your Current Balance: ₹ " + String.format("%.2f", balance));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == backBtn) {
            setVisible(false);
            new Transactions(pinNumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new BalanceEnquiry("1234").setVisible(true); // test with your PIN
    }
}

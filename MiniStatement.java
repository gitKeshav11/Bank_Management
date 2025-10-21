package Bank_Management;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class MiniStatement extends JFrame {

    JLabel bankLabel, cardLabel, miniLabel, balanceLabel;

    // Constructor
    public MiniStatement(String pinnumber) {
        setTitle("Mini Statement");
        setLayout(null);

        bankLabel = new JLabel("State Bank of Code");
        bankLabel.setBounds(150, 20, 300, 20);
        bankLabel.setFont(new Font("System", Font.BOLD, 18));
        add(bankLabel);

        cardLabel = new JLabel();
        cardLabel.setBounds(20, 70, 350, 20);
        cardLabel.setFont(new Font("System", Font.PLAIN, 14));
        add(cardLabel);

        miniLabel = new JLabel();
        miniLabel.setBounds(20, 120, 400, 300);
        miniLabel.setFont(new Font("Monospaced", Font.PLAIN, 13));
        add(miniLabel);

        balanceLabel = new JLabel();
        balanceLabel.setBounds(20, 440, 400, 25);
        balanceLabel.setFont(new Font("System", Font.BOLD, 15));
        add(balanceLabel);

        // 🧠 Step 1: Get Card Number from login table
        try {
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("SELECT * FROM login WHERE pin = '" + pinnumber + "'");
            if (rs.next()) {
                String cardNo = rs.getString("cardNumber");
                // Mask middle digits for security
                cardLabel.setText("Card Number: " + cardNo.substring(0, 4) + "XXXXXXXX" + cardNo.substring(12));
            } else {
                cardLabel.setText("No card found for this PIN");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error fetching card number: " + e.getMessage());
            e.printStackTrace();
        }

        // 🧾 Step 2: Fetch transaction history and calculate balance
        try {
            Conn conn2 = new Conn();
            int balance = 0;
            ResultSet rs = conn2.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pinnumber + "' ORDER BY date DESC");

            StringBuilder statement = new StringBuilder("<html>");
            while (rs.next()) {
                String date = rs.getString("date");
                String type = rs.getString("type");
                String amt = rs.getString("amount");
                statement.append(date + "&nbsp;&nbsp;&nbsp;" + type + "&nbsp;&nbsp;&nbsp;Rs " + amt + "<br><br>");

                if (type.equalsIgnoreCase("Deposit")) {
                    balance += rs.getInt("amount");
                } else if (type.equalsIgnoreCase("Withdraw")) {
                    balance -= rs.getInt("amount");
                }
            }
            statement.append("</html>");

            if (statement.toString().equals("<html></html>")) {
                miniLabel.setText("<html>No Transactions Found</html>");
            } else {
                miniLabel.setText(statement.toString());
            }

            balanceLabel.setText("Total Balance: Rs " + balance);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error fetching transactions: " + e.getMessage());
            e.printStackTrace();
        }

        // Window settings
        getContentPane().setBackground(Color.WHITE);
        setSize(450, 550);
        setLocation(700, 150);
        setVisible(true);
    }

    public static void main(String args[]) {
        // 🔹 Test with your real PIN (e.g., "1234")
        new MiniStatement("1234").setVisible(true);
    }
}


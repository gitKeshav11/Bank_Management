package Bank_Management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.util.Date;

public class Withdrawl extends JFrame implements ActionListener {

    JTextField amount;
    JButton withdraw, back;
    String pin;

    Withdrawl(String pinNumber) {
        this.pin = pinNumber;

        setLayout(null);

        // Background Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Bank_Management/icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        // Label on background
        JLabel text = new JLabel("Enter the amount you want to Withdraw");
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setBounds(170, 300, 400, 20);
        image.add(text);

        // Text field
        amount = new JTextField();
        amount.setFont(new Font("Raleway", Font.BOLD, 20));
        amount.setBounds(170, 350, 320, 30);
        image.add(amount);

        // Withdraw button
        withdraw = new JButton("Withdraw");
        withdraw.setBounds(170, 400, 150, 30);
        withdraw.addActionListener(this);
        image.add(withdraw);

        // Back button
        back = new JButton("Back");
        back.setBounds(340, 400, 150, 30);
        back.addActionListener(this);
        image.add(back);

        // Frame settings
        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == withdraw) {
            String number = amount.getText().trim();
            Date date = new Date();

            if (number.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter the amount you want to withdraw!");
                return;
            }

            try {
                Conn conn = new Conn();

                // Check available balance
                double balance = 0;
                ResultSet rs = conn.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pin + "'");
                while (rs.next()) {
                    if (rs.getString("type").equalsIgnoreCase("Deposit")) {
                        balance += rs.getDouble("amount");
                    } else {
                        balance -= rs.getDouble("amount");
                    }
                }

                double withdrawAmount = Double.parseDouble(number);

                if (withdrawAmount > balance) {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance!");
                    return;
                }

                // Insert withdraw record
                String query = "INSERT INTO bank (pin, date, type, amount) VALUES ('" + pin + "', NOW(), 'Withdraw', '" + withdrawAmount + "')";
                conn.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "Rs " + withdrawAmount + " withdrawn successfully!");
                setVisible(false);
                new Transactions(pin).setVisible(true);

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(pin).setVisible(true);
        }
    }

    public static void main(String args[]) {
        new Withdrawl("1234").setVisible(true);
    }
}

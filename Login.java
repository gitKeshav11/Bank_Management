package Bank_Management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JButton login, clear, signup;
    JTextField cardField;
    JPasswordField pinField;

    public Login() {
        setTitle("Automated Teller Machine");
        setLayout(null);

        // Logo (optional)
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Bank_Management/icons/logo.png"));
        Image i2 = i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel label = new JLabel(i3);
        label.setBounds(70, 10, 100, 100);
        add(label);

        JLabel heading = new JLabel("Welcome to ATM");
        heading.setFont(new Font("Oswald", Font.BOLD, 38));
        heading.setBounds(200, 40, 400, 40);
        add(heading);

        // Card Number
        JLabel cardNumberLabel = new JLabel("Card No.");
        cardNumberLabel.setFont(new Font("Raleway", Font.BOLD, 28));
        cardNumberLabel.setBounds(120, 150, 150, 30);
        add(cardNumberLabel);

        cardField = new JTextField();
        cardField.setBounds(300, 150, 250, 30);
        cardField.setFont(new Font("Arial", Font.BOLD, 14));
        add(cardField);

        // PIN
        JLabel pinLabel = new JLabel("Pin:");
        pinLabel.setFont(new Font("Raleway", Font.BOLD, 28));
        pinLabel.setBounds(120, 220, 150, 30);
        add(pinLabel);

        pinField = new JPasswordField();
        pinField.setBounds(300, 220, 250, 30);
        pinField.setFont(new Font("Arial", Font.BOLD, 14));
        add(pinField);

        // Buttons
        login = new JButton("SIGN IN");
        login.setBounds(300, 300, 100, 30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        add(login);

        clear = new JButton("CLEAR");
        clear.setBounds(450, 300, 100, 30);
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.addActionListener(this);
        add(clear);

        signup = new JButton("SIGN UP");
        signup.setBounds(300, 350, 250, 30);
        signup.setBackground(Color.BLACK);
        signup.setForeground(Color.WHITE);
        signup.addActionListener(this);
        add(signup);

        getContentPane().setBackground(Color.WHITE);

        setSize(800,480);
        setLocation(350,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }


    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == clear) {
            cardField.setText("");
            pinField.setText("");
        }


        else if (ae.getSource() == login) {


            Conn conn = new Conn();
            String cardNumber = cardField.getText().trim();
            String pinNumber = new String(pinField.getPassword()).trim(); // FIXED
            String query = "select * from login where cardNumber = '" + cardNumber + "' and pin = '" + pinNumber + "'";

            try {
                ResultSet rs = conn.s.executeQuery(query);

                if (rs.next()) {
                    setVisible(false);
                    new Transactions(pinNumber).setVisible(true);
                }
                else {
                    JOptionPane.showMessageDialog(null, "Incorrect Card Number or PIN");
                }
            }

            catch (Exception e) {
                System.out.print(e);
            }

        } else if (ae.getSource() == signup) {
            setVisible(false);
            new SignUp().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
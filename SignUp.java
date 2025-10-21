package Bank_Management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import com.toedter.calendar.JDateChooser;

public class SignUp extends JFrame implements ActionListener {

    long random;
    JTextField nameField, FnameField, Dob, EmailField, AddressField, CityField, StateField, PincodeField;
    JRadioButton male, female,transgender, married, unmarried, other;
    JButton next;
    JDateChooser dateChooser;


    SignUp() {
        Random ran = new Random();
        random = Math.abs((ran.nextLong() % 9000L) + 1000L);

        // Application Form Number
        JLabel formNo = new JLabel("APPLICATION FORM NO. " + random, SwingConstants.CENTER);
        formNo.setFont(new Font("Raleway", Font.BOLD, 38));
        formNo.setBounds(0, 20, 850, 40); // frame ki full width
        add(formNo);


        // Page Title - just below application form
        JLabel personalDetails = new JLabel("Page 1: Personal Details", SwingConstants.CENTER);
        personalDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        personalDetails.setBounds(0, 80, 850, 30); // same width, niche show hoga
        add(personalDetails);

        // Name
        JLabel name = new JLabel("Name: ");
        name.setFont(new Font("Raleway",Font.BOLD, 20));
        name.setBounds(100, 140,100,30);
        add(name);

        nameField = new JTextField();
        nameField.setFont(new Font("Arial", Font.PLAIN, 14));
        nameField.setBounds(300, 140, 400, 30);
        add(nameField);

        // Father Name
        JLabel Fname = new JLabel("Father's Name: ");
        Fname.setFont(new Font("Raleway",Font.BOLD, 20));
        Fname.setBounds(100, 190,200,30);
        add(Fname);

        FnameField = new JTextField();
        FnameField.setFont(new Font("Arial", Font.PLAIN, 14));
        FnameField.setBounds(300, 190, 400, 30);
        add(FnameField);


        // Date Of Birth
        JLabel Dob = new JLabel("Date of Birth: ");
        Dob.setFont(new Font("Raleway",Font.BOLD, 20));
        Dob.setBounds(100, 240,200,30);
        add(Dob);

        dateChooser =new JDateChooser();
        dateChooser.setBounds(300, 240, 400, 30);
        dateChooser.setForeground(Color.RED);
        dateChooser.setDateFormatString("dd-MM-yyyy");
        add(dateChooser);



        // Gender
        JLabel Gender = new JLabel("Gender: ");
        Gender.setFont(new Font("Raleway",Font.BOLD, 20));
        Gender.setBounds(100, 290,200,30);
        add(Gender);

        male= new JRadioButton("Male");
        male.setBounds(300, 290, 90, 30);
        male.setFont(new Font("Raleway", Font.BOLD,16));
        male.setBackground(Color.WHITE);
        add(male);

        female= new JRadioButton("Female");
        female.setBounds(420, 290, 120, 30);
        female.setFont(new Font("Raleway", Font.BOLD,16));
        female.setBackground(Color.WHITE);
        add(female);

        transgender= new JRadioButton("Transgender");
        transgender.setBounds(560, 290, 150, 30);
        transgender.setFont(new Font("Raleway", Font.BOLD,16));
        transgender.setBackground(Color.WHITE);
        add(transgender);

        ButtonGroup gendergroup=new ButtonGroup();
        gendergroup.add(male);
        gendergroup.add(female);
        gendergroup.add(transgender);



        // Email
        JLabel Email = new JLabel("E-mail Address: ");
        Email.setFont(new Font("Raleway",Font.BOLD, 20));
        Email.setBounds(100, 340,200,30);
        add(Email);

        EmailField = new JTextField();
        EmailField.setFont(new Font("Arial", Font.PLAIN, 14));
        EmailField.setBounds(300, 340, 400, 30);
        add(EmailField);


        // Marital Status
        JLabel Marital = new JLabel("Marital Status: ");
        Marital.setFont(new Font("Raleway",Font.BOLD, 20));
        Marital.setBounds(100, 390,200,30);
        add(Marital);

        married= new JRadioButton("Married");
        married.setBounds(300, 390, 100, 30);
        married.setFont(new Font("Raleway", Font.BOLD,16));
        married.setBackground(Color.WHITE);
        add(married);

        unmarried= new JRadioButton("Unmarried");
        unmarried.setBounds(420, 390, 120, 30);
        unmarried.setFont(new Font("Raleway", Font.BOLD,16));
        unmarried.setBackground(Color.WHITE);
        add(unmarried);

        other= new JRadioButton("Other");
        other.setBounds(560, 390, 120, 30);
        other.setFont(new Font("Raleway", Font.BOLD,16));
        other.setBackground(Color.WHITE);
        add(other);

        ButtonGroup maritalgroup=new ButtonGroup();
        maritalgroup.add(married);
        maritalgroup.add(unmarried);
        maritalgroup.add(other);



        //Address  ........
        JLabel Address = new JLabel("Address: ");
        Address.setFont(new Font("Raleway",Font.BOLD, 20));
        Address.setBounds(100, 440,200,30);
        add(Address);

        AddressField = new JTextField();
        AddressField.setFont(new Font("Arial", Font.PLAIN, 14));
        AddressField.setBounds(300, 440, 400, 30);
        add(AddressField);


        // City......
        JLabel City = new JLabel("City: ");
        City.setFont(new Font("Raleway",Font.BOLD, 20));
        City.setBounds(100, 490,200,30);
        add(City);

        CityField = new JTextField();
        CityField.setFont(new Font("Arial", Font.PLAIN, 14));
        CityField.setBounds(300, 490, 400, 30);
        add(CityField);


        // City.......
        JLabel State = new JLabel("State: ");
        State.setFont(new Font("Raleway",Font.BOLD, 20));
        State.setBounds(100, 540,200,30);
        add(State);

        // State .......
        StateField = new JTextField();
        StateField.setFont(new Font("Arial", Font.PLAIN, 14));
        StateField.setBounds(300, 540, 400, 30);
        add(StateField);

        // Pincode.....
        JLabel Pincode = new JLabel("Pin Code: ");
        Pincode.setFont(new Font("Raleway",Font.BOLD, 20));
        Pincode.setBounds(100, 590,200,30);
        add(Pincode);

        PincodeField = new JTextField();
        PincodeField.setFont(new Font("Arial", Font.PLAIN, 14));
        PincodeField.setBounds(300, 590, 400, 30);
        add(PincodeField);

        next = new JButton(" Next ");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway",Font.BOLD, 16));
        next.setBounds(580, 660, 120, 30);
        next.addActionListener(this);
        add(next);


        // Frame settings
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setSize(850, 800);
        setLocation(350, 10);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String formNo = String.valueOf(random);
        String name = nameField.getText();
        String Fname = FnameField.getText();
        String Dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
        String gender = null;

        if (male.isSelected()) {
            gender = "Male";
        } else if (female.isSelected()) {
            gender = "Female";
        } else if (transgender.isSelected()) {
            gender = "Transgender";
        }

        String Email = EmailField.getText();
        String Marital = null;

        if (married.isSelected()) {
            Marital = "Married";
        } else if (unmarried.isSelected()) {
            Marital = "Unmarried";
        } else if (other.isSelected()) {
            Marital = "Other";
        }

        String Address = AddressField.getText();
        String City = CityField.getText();
        String State = StateField.getText();
        String Pin = PincodeField.getText();

     /*   try {
            if (name.equals("")) {
                JOptionPane.showMessageDialog(null, "Name is Required");
            } else {
                Conn c = new Conn();
                String query = "INSERT INTO signup VALUES('" + formNo + "','" + name + "','" + Fname + "','" + Dob + "','" + gender + "','" + Email + "','" + Marital + "','" + Address + "','" + City + "','" + State + "','" + Pin + "')";
                c.s.executeUpdate(query);

                // Proceed to next page (SignUp2)
                setVisible(false);
                new SignUp2(formNo).setVisible(true); // assuming SignUp2 accepts formNo
            }
        } catch (Exception e) {
            System.out.println(e);
        } */


        try {
            if (name.equals("")) {
                JOptionPane.showMessageDialog(null, "Name is Required");
            } else {
                Conn c = new Conn();
                String query = "INSERT INTO signup(formno, name, fname, dob, gender, email, marital, address, city, state, pin) " +
                        "VALUES('" + formNo + "','" + name + "','" + Fname + "','" + Dob + "','" + gender + "','" + Email + "','" + Marital + "','" + Address + "','" + City + "','" + State + "','" + Pin + "')";
                c.s.executeUpdate(query);

                // Proceed to next page (SignUp2)
                setVisible(false);
                new SignUp2(formNo).setVisible(true);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }



    public static void main(String[] args) {
        new SignUp();
    }
}

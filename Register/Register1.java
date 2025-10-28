package Register;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.Random;

import Login.Login;
import com.toedter.calendar.JDateChooser;

public class Register1 extends JFrame implements ActionListener {

    JLabel formNumberLabel, page1Label;
    JLabel nameLabel, fatherLabel, dateOfBirthLabel, genderLabel, emailLabel;
    JLabel martialLabel, addressLabel, cityLabel, stateLabel, pinLabel;
    JTextField nameField, fatherField, emailField;
    JTextField addressField, cityField, stateField, pinField;
    JRadioButton maleButton, femaleButton, marriedButton, unmarriedButton;
    JDateChooser dateChooser;
    JButton nextButton, cancelButton;
    long formNumber;
    String name, father, dateOfBirth, gender;
    String email, martial, address, city, state, pin;

    public Register1() {
        setSize(850,800);
        setLocation(350, 10);
        setTitle("Register");
        getContentPane().setBackground(Color.WHITE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        Random rand = new Random();
        formNumber = Math.abs((rand.nextLong() % 9000L) + 1000L);

        formNumberLabel = new JLabel("APPLICATION FORM NO." + formNumber);
        formNumberLabel.setFont(new Font("Serif", Font.BOLD, 40));
        formNumberLabel.setBounds(130, 10, 800, 100);
        add(formNumberLabel);

        page1Label = new JLabel("Page 1: Personal Details");
        page1Label.setFont(new Font("Serif", Font.BOLD, 20));
        page1Label.setBounds(300, 50, 800, 100);
        add(page1Label);

        nameLabel = new JLabel("Name:");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 18));
        nameLabel.setBounds(80, 120, 200, 30);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setFont(new Font("Arial", Font.PLAIN, 18));
        nameField.setBounds(300, 120, 300, 30);
        add(nameField);

        fatherLabel = new JLabel("Father's Name:");
        fatherLabel.setFont(new Font("Arial", Font.BOLD, 18));
        fatherLabel.setBounds(80, 170, 200, 30);
        add(fatherLabel);

        fatherField = new JTextField();
        fatherField.setFont(new Font("Arial", Font.PLAIN, 18));
        fatherField.setBounds(300, 170, 300, 30);
        add(fatherField);

        dateOfBirthLabel = new JLabel("Date of Birth:");
        dateOfBirthLabel.setFont(new Font("Arial", Font.BOLD, 18));
        dateOfBirthLabel.setBounds(80, 220, 200, 30);
        add(dateOfBirthLabel);

        dateChooser = new JDateChooser();
        dateChooser.setFont(new Font("Arial", Font.BOLD, 16));
        dateChooser.setBounds(300, 220, 300, 30);
        add(dateChooser);

        genderLabel = new JLabel("Gender:");
        genderLabel.setFont(new Font("Arial", Font.BOLD, 18));
        genderLabel.setBounds(80, 270, 200, 50);
        add(genderLabel);

        maleButton = new JRadioButton("Male");
        maleButton.setFont(new Font("Arial", Font.BOLD, 16));
        maleButton.setBounds(300, 270, 100, 30);
        maleButton.setBackground(Color.WHITE);
        add(maleButton);
        femaleButton = new JRadioButton("Female");
        femaleButton.setFont(new Font("Arial", Font.BOLD, 16));
        femaleButton.setBounds(400, 270, 100, 30);
        femaleButton.setBackground(Color.WHITE);
        add(femaleButton);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleButton);
        genderGroup.add(femaleButton);

        maleButton.setSelected(true);

        emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Arial", Font.BOLD, 18));
        emailLabel.setBounds(80, 320, 200, 30);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setFont(new Font("Arial", Font.PLAIN, 18));
        emailField.setBounds(300, 320, 300, 30);
        add(emailField);

        martialLabel = new JLabel("Martial Status:");
        martialLabel.setFont(new Font("Arial", Font.BOLD, 18));
        martialLabel.setBounds(80, 370, 200, 30);
        add(martialLabel);

        marriedButton = new JRadioButton("Married");
        marriedButton.setFont(new Font("Arial", Font.BOLD, 16));
        marriedButton.setBounds(300, 370, 100, 30);
        marriedButton.setBackground(Color.WHITE);
        add(marriedButton);
        unmarriedButton = new JRadioButton("Unmarried");
        unmarriedButton.setFont(new Font("Arial", Font.BOLD, 16));
        unmarriedButton.setBounds(400, 370, 150, 30);
        unmarriedButton.setBackground(Color.WHITE);
        add(unmarriedButton);

        ButtonGroup martialGroup = new ButtonGroup();
        martialGroup.add(marriedButton);
        martialGroup.add(unmarriedButton);

        marriedButton.setSelected(true);

        addressLabel = new JLabel("Address:");
        addressLabel.setFont(new Font("Arial", Font.BOLD, 18));
        addressLabel.setBounds(80, 420, 200, 30);
        add(addressLabel);

        addressField = new JTextField();
        addressField.setFont(new Font("Arial", Font.PLAIN, 18));
        addressField.setBounds(300, 420, 300, 30);
        add(addressField);

        cityLabel = new JLabel("City:");
        cityLabel.setFont(new Font("Arial", Font.BOLD, 18));
        cityLabel.setBounds(80, 470, 200, 30);
        add(cityLabel);

        cityField = new JTextField();
        cityField.setFont(new Font("Arial", Font.PLAIN, 18));
        cityField.setBounds(300, 470, 300, 30);
        add(cityField);

        stateLabel = new JLabel("State:");
        stateLabel.setFont(new Font("Arial", Font.BOLD, 18));
        stateLabel.setBounds(80, 520, 200, 30);
        add(stateLabel);

        stateField = new JTextField();
        stateField.setFont(new Font("Arial", Font.PLAIN, 18));
        stateField.setBounds(300, 520, 300, 30);
        add(stateField);

        pinLabel = new JLabel("Pin Code:");
        pinLabel.setFont(new Font("Arial", Font.BOLD, 18));
        pinLabel.setBounds(80, 570, 200, 30);
        add(pinLabel);

        pinField = new JTextField();
        pinField.setFont(new Font("Arial", Font.PLAIN, 18));
        pinField.setBounds(300, 570, 300, 30);
        add(pinField);

        nextButton = new JButton("Next");
        nextButton.setFont(new Font("Arial", Font.BOLD, 18));
        nextButton.setBounds(650, 660, 100, 30);
        nextButton.setBackground(Color.BLACK);
        nextButton.setForeground(Color.WHITE);
        nextButton.addActionListener(this);
        add(nextButton);

        cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Arial", Font.BOLD, 18));
        cancelButton.setBounds(100, 660, 100, 30);
        cancelButton.setBackground(Color.RED);
        cancelButton.setForeground(Color.WHITE);
        cancelButton.addActionListener(this);
        add(cancelButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == nextButton){
            name = nameField.getText();
            father = fatherField.getText();
            dateOfBirth = ((JTextField)dateChooser.getDateEditor().getUiComponent()).getText();
            gender = "Male";
            if (femaleButton.isSelected()) gender = "Female";
            email = emailField.getText();
            martial = "Married";
            if (unmarriedButton.isSelected()) martial = "UnMarried";
            address = addressField.getText();
            city = cityField.getText();
            state = stateField.getText();
            pin = pinField.getText();

            if(name.equals("")) {JOptionPane.showMessageDialog(null, "Name field can't be empty"); return;}
            if(father.equals("")) {JOptionPane.showMessageDialog(null, "Father's Name field can't be empty"); return;}
            if(dateOfBirth.equals("")) {JOptionPane.showMessageDialog(null, "Date Of Birth field can't be empty"); return;}
            if(email.equals("")) {JOptionPane.showMessageDialog(null, "Email field can't be empty"); return;}
            if(address.equals("")) {JOptionPane.showMessageDialog(null, "Address field can't be empty"); return;}
            if(city.equals("")) {JOptionPane.showMessageDialog(null, "City field can't be empty"); return;}
            if(state.equals("")) {JOptionPane.showMessageDialog(null, "State field can't be empty"); return;}
            if(pin.equals("")) {JOptionPane.showMessageDialog(null, "Pin Code field can't be empty"); return;}

            try (Connection conn = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem", "root", "Nitzan101")) {
                Statement s = conn.createStatement();
//                String deleteQuery = "drop table if exists register1";
//                s.execute(deleteQuery);
                String query1 = "Create table if not exists register1(" +
                        "form BIGINT primary key," +
                        "fullName varchar(50)," +
                        "fatherName varchar(50)," +
                        "dateOfBirth varchar(50)," +
                        "gender varchar(50)," +
                        "email varchar(50)," +
                        "martial varchar(50)," +
                        "adress varchar(50)," +
                        "city varchar(50)," +
                        "state varchar(50)," +
                        "pin varchar(50))";
                s.execute(query1);
                String query2 = "insert into register1 values ("+ formNumber + ", '" + name + "', '" +
                        father + "', '" + dateOfBirth + "', '" + gender + "', '" + email + "', '" +
                        martial + "', '" + address + "', '" + city + "', '" + state + "', '" + pin + "')";
                s.execute(query2);
            }
            catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            dispose();
            new Register2(formNumber);
        }
        else if (e.getSource() == cancelButton){
            dispose();
            new Login();
        }
    }

    public static void main(String[] args) {
        new Register1();
    }
}

package Register;

import Login.Login;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import Login.Login;

public class Register3 extends JFrame implements ActionListener {

    JLabel page3Label;
    JLabel AccountTypeLabel, cardNumLabel, numberLabel, cardDetailLabel;
    JLabel pinLabel, pinNumLabel, pinDetailLabel, servicesLabel;
    JRadioButton r1, r2, r3, r4;
    JRadioButton c1, c2, c3, c4, c5, c6, c7;
    JButton submitButton, cancelButton;
    long formNumber;
    String accountType, cardNum, pin, services;
    JLabel erorMessageLabel;

    public Register3(long formNumber) {
        setSize(850,800);
        setLocation(350, 10);
        setTitle("Register");
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int result = JOptionPane.showConfirmDialog(
                        Register3.this,
                        "Are you sure you want to exit?",
                        "Confirm Exit",
                        JOptionPane.YES_NO_OPTION
                );

                if (result == JOptionPane.YES_OPTION) {
                    try(Connection conn = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem", "root", "Nitzan101")){
                        Statement s = conn.createStatement();
                        String query1 = "Delete from register1 where form = '" + formNumber + "'";
                        s.execute(query1);
                        String query2 = "Delete from register2 where form = '" + formNumber + "'";
                        s.execute(query2);
                    }
                    catch(SQLException ex) {
                        throw new RuntimeException(ex);
                    }
                    System.exit(0);
                }
            }
        });

        this.formNumber = formNumber;

        page3Label = new JLabel("Page 3: Account Details");
        page3Label.setFont(new Font("Serif", Font.BOLD, 20));
        page3Label.setBounds(300, 50, 800, 100);
        add(page3Label);

        AccountTypeLabel = new JLabel("Account Type:");
        AccountTypeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        AccountTypeLabel.setBounds(80, 120, 200, 30);
        add(AccountTypeLabel);

        r1 = new JRadioButton("Saving Account");
        r1.setFont(new Font("Arial", Font.BOLD, 16));
        r1.setBounds(300, 120, 200, 30);
        r1.setBackground(Color.WHITE);
        add(r1);

        r2 = new JRadioButton("Fixed Deposit Account");
        r2.setFont(new Font("Arial", Font.BOLD, 16));
        r2.setBounds(500, 120, 200, 30);
        r2.setBackground(Color.WHITE);
        add(r2);

        r3 = new JRadioButton("Current Account");
        r3.setFont(new Font("Arial", Font.BOLD, 16));
        r3.setBounds(300, 170, 200, 30);
        r3.setBackground(Color.WHITE);
        add(r3);

        r4 = new JRadioButton("Recurring Deposit Account");
        r4.setFont(new Font("Arial", Font.BOLD, 16));
        r4.setBounds(500, 170, 200, 30);
        r4.setBackground(Color.WHITE);
        add(r4);

        ButtonGroup accountTypeGroup = new ButtonGroup();
        accountTypeGroup.add(r1); accountTypeGroup.add(r2);
        accountTypeGroup.add(r3); accountTypeGroup.add(r4);

        r1.setSelected(true);

        cardNumLabel = new JLabel("Card Number:");
        cardNumLabel.setFont(new Font("Arial", Font.BOLD, 18));
        cardNumLabel.setBounds(80, 220, 200, 30);
        add(cardNumLabel);

        SecureRandom rand = new SecureRandom();
        BigInteger cardNumber = new BigInteger(53, rand);
        cardNum = "" + cardNumber;
        while (cardNum.length() < 16) cardNum = "0" + cardNum;

        numberLabel = new JLabel("XXXX-XXXX-XXXX-" + cardNum.substring(cardNum.length() - 4));
        numberLabel.setFont(new Font("Arial", Font.BOLD, 18));
        numberLabel.setBounds(300, 220, 300, 30);
        add(numberLabel);

        cardDetailLabel = new JLabel("Your 16 digits card number");
        cardDetailLabel.setFont(new Font("Arial", Font.BOLD, 12));
        cardDetailLabel.setBounds(325, 240, 300, 30);
        add(cardDetailLabel);

        pinLabel = new JLabel("PIN:");
        pinLabel.setFont(new Font("Arial", Font.BOLD, 18));
        pinLabel.setBounds(80, 290, 200, 30);
        add(pinLabel);

        pin = "" + rand.nextInt(10000);
        while (pin.length() < 4) pin = "0" + pin;

        pinNumLabel = new JLabel(pin);
        pinNumLabel.setFont(new Font("Arial", Font.BOLD, 18));
        pinNumLabel.setBounds(300, 290, 200, 30);
        add(pinNumLabel);

        pinDetailLabel = new JLabel("Your 4 digits password");
        pinDetailLabel.setFont(new Font("Arial", Font.BOLD, 12));
        pinDetailLabel.setBounds(270, 310, 300, 30);
        add(pinDetailLabel);

        servicesLabel = new JLabel("Services Required:");
        servicesLabel.setFont(new Font("Arial", Font.BOLD, 18));
        servicesLabel.setBounds(80, 360, 300, 30);
        add(servicesLabel);

        c1 = new JRadioButton("ATM Card");
        c1.setFont(new Font("Arial", Font.BOLD, 16));
        c1.setBounds(300, 360, 200, 30);
        c1.setBackground(Color.WHITE);
        add(c1);

        c2 = new JRadioButton("Internet Banking");
        c2.setFont(new Font("Arial", Font.BOLD, 16));
        c2.setBounds(500, 360, 200, 30);
        c2.setBackground(Color.WHITE);
        add(c2);

        c3 = new JRadioButton("Mobile Banking");
        c3.setFont(new Font("Arial", Font.BOLD, 16));
        c3.setBounds(300, 410, 200, 30);
        c3.setBackground(Color.WHITE);
        add(c3);

        c4 = new JRadioButton("Email & SMS Alerts");
        c4.setFont(new Font("Arial", Font.BOLD, 16));
        c4.setBounds(500, 410, 200, 30);
        c4.setBackground(Color.WHITE);
        add(c4);

        c5 = new JRadioButton("Cheque Book");
        c5.setFont(new Font("Arial", Font.BOLD, 16));
        c5.setBounds(300, 460, 200, 30);
        c5.setBackground(Color.WHITE);
        add(c5);
        c6 = new JRadioButton("E-Statement");
        c6.setFont(new Font("Arial", Font.BOLD, 16));
        c6.setBounds(500, 460, 200, 30);
        c6.setBackground(Color.WHITE);
        add(c6);

        c7 = new JRadioButton("<html>I here by declares that the above entered details<br> are correct to the best of my knowledge</html>");
        c7.setFont(new Font("Arial", Font.BOLD, 14));
        c7.setBounds(230, 580, 400, 40);
        c7.setBackground(Color.WHITE);
        add(c7);

        erorMessageLabel = new JLabel("must confirm");
        erorMessageLabel.setFont(new Font("Arial", Font.BOLD, 16));
        erorMessageLabel.setBounds(120, 580, 200, 30);
        erorMessageLabel.setForeground(Color.RED);
        erorMessageLabel.setVisible(false);
        add(erorMessageLabel);

        submitButton = new JButton("Submit");
        submitButton.setFont(new Font("Arial", Font.BOLD, 18));
        submitButton.setBounds(410, 640, 100, 30);
        submitButton.setBackground(Color.BLACK);
        submitButton.setForeground(Color.WHITE);
        submitButton.addActionListener(this);
        add(submitButton);

        cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Arial", Font.BOLD, 18));
        cancelButton.setBounds(280, 640, 100, 30);
        cancelButton.setBackground(Color.RED);
        cancelButton.setForeground(Color.WHITE);
        cancelButton.addActionListener(this);
        add(cancelButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitButton){
            accountType = "Saving Account";
            if (r2.isSelected()) accountType = "Fixed Deposit Account";
            else if (r3.isSelected()) accountType = "Current Account";
            else if (r4.isSelected()) accountType = "Recurring Deposit Account";

            services = "";
            if (c1.isSelected()) services = services + "ATM Card, ";
            if (c2.isSelected()) services = services + "Internet Banking, ";
            if (c3.isSelected()) services = services + "Mobile Banking, ";
            if (c4.isSelected()) services = services + "Email & SMS Alerts, ";
            if (c5.isSelected()) services = services + "Cheque Book, ";
            if (c6.isSelected()) services = services + "E-Statement, ";
            if(!services.isEmpty())services = services.substring(0, services.length() - 2);

            if(!c7.isSelected()){erorMessageLabel.setVisible(true); return; }
            try(Connection conn = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem", "root", "Nitzan101")){
                Statement s = conn.createStatement();
//                String deleteQuery = "Drop table if exists register3";
//                s.execute(deleteQuery);
                String query1 = "create table if not exists register3(" +
                        "form BIGINT primary key," +
                        "accountType varchar(50)," +
                        "cardnumber varchar(50)," +
                        "pinnumber varchar(50)," +
                        "services varchar(100)," +
                        "amount BIGINT)";
                s.execute(query1);
                String query2 = "insert into register3 values(" +
                        formNumber + ", '" + accountType + "', '" +
                        cardNum + "', '" + pin + "', '" + services + "', 0)";
                s.execute(query2);

                dispose();
                JOptionPane.showMessageDialog(null, "<html>New account has registered successfully!<br>card number: " + cardNum + "<br>pin: " + pin + "</html>");
                new Login();
            }
            catch(SQLException ex) {
                throw new RuntimeException(ex);
            }
        }
        else if (e.getSource() == cancelButton){
            try(Connection conn = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem", "root", "Nitzan101")){
                Statement s = conn.createStatement();
                String query1 = "Delete from register1 where form = '" + formNumber + "'";
                s.execute(query1);
                String query2 = "Delete from register2 where form = '" + formNumber + "'";
                s.execute(query2);
                dispose();
                new Login();
            }
            catch(SQLException ex) {
                throw new RuntimeException(ex);
            }

        }
    }

    public static void main(String[] args) {
        new Register3(152);
    }
}


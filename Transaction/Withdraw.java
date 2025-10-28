package Transaction;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Withdraw extends JFrame implements ActionListener {

    long formNumber;
    JLabel imageLabel, titleLabel;
    JButton b1, b2, b3, b4, b5, b6, b7, backButton;
    JTextField otherField;

    public Withdraw(long formNumber) {

        this.formNumber = formNumber;
        setLayout(null);
        setSize(800,850);
        setLocation(340,0);
        getContentPane().setBackground(Color.WHITE);
        setTitle("Deposit");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon i1 = new ImageIcon(getClass().getResource("/icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(800, 850, Image.SCALE_DEFAULT);
        ImageIcon image = new ImageIcon(i2);
        imageLabel = new JLabel(image);
        imageLabel.setBounds(0,0,800,850);
        add(imageLabel);

        titleLabel = new JLabel("What amount would you like to withdraw?");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setBounds(150,235,400,100);
        titleLabel.setForeground(Color.WHITE);
        imageLabel.add(titleLabel);

        b1 = new JButton("50");
        b1.setFont(new Font("Arial", Font.BOLD, 18));
        b1.setBackground(Color.WHITE);
        b1.setForeground(Color.BLACK);
        b1.setBounds(145, 393, 140, 28);
        b1.addActionListener(this);
        imageLabel.add(b1);

        b2 = new JButton("100");
        b2.setFont(new Font("Arial", Font.BOLD, 18));
        b2.setBackground(Color.WHITE);
        b2.setForeground(Color.BLACK);
        b2.setBounds(312, 393, 140, 28);
        b2.addActionListener(this);
        imageLabel.add(b2);

        b3 = new JButton("200");
        b3.setFont(new Font("Arial", Font.BOLD, 18));
        b3.setBackground(Color.WHITE);
        b3.setForeground(Color.BLACK);
        b3.setBounds(145, 425, 140, 28);
        b3.addActionListener(this);
        imageLabel.add(b3);

        b4 = new JButton("500");
        b4.setFont(new Font("Arial", Font.BOLD, 18));
        b4.setBackground(Color.WHITE);
        b4.setForeground(Color.BLACK);
        b4.setBounds(312, 425, 140, 28);
        b4.addActionListener(this);
        imageLabel.add(b4);

        b5 = new JButton("1000");
        b5.setFont(new Font("Arial", Font.BOLD, 18));
        b5.setBackground(Color.WHITE);
        b5.setForeground(Color.BLACK);
        b5.setBounds(145, 458, 140, 28);
        b5.addActionListener(this);
        imageLabel.add(b5);

        b6 = new JButton("2000");
        b6.setFont(new Font("Arial", Font.BOLD, 18));
        b6.setBackground(Color.WHITE);
        b6.setForeground(Color.BLACK);
        b6.setBounds(312, 458, 140, 28);
        b6.addActionListener(this);
        imageLabel.add(b6);

        b7 = new JButton("Other:");
        b7.setFont(new Font("Arial", Font.BOLD, 14));
        b7.setBackground(Color.WHITE);
        b7.setForeground(Color.BLACK);
        b7.setBounds(145, 491, 80, 28);
        b7.addActionListener(this);
        imageLabel.add(b7);

        otherField = new JTextField();
        otherField.setFont(new Font("Arial", Font.BOLD, 14));
        otherField.setBackground(Color.WHITE);
        otherField.setForeground(Color.BLACK);
        otherField.setBounds(225, 491, 60, 28);
        imageLabel.add(otherField);

        backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 18));
        backButton.setBackground(Color.WHITE);
        backButton.setForeground(Color.BLACK);
        backButton.setBounds(312, 491, 140, 28);
        backButton.addActionListener(this);
        imageLabel.add(backButton);


        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        if (source == backButton) dispose();
        else{
            long amount = 0;
            long toSubtract = 0;
            if (source == b1) toSubtract = 50;
            else if (source == b2) toSubtract = 100;
            else if (source == b3) toSubtract = 200;
            else if (source == b4) toSubtract = 500;
            else if (source == b5) toSubtract = 1000;
            else if (source == b6) toSubtract = 2000;
            else if (source == b7) {
                String text = otherField.getText();
                if (text.equals("")){
                    JOptionPane.showMessageDialog(null, "Please enter the amount you would like to withdraw");
                    return;
                }
                else{
                    try{
                        toSubtract = Long.parseLong(text);
                    }
                    catch (NumberFormatException ex){
                        JOptionPane.showMessageDialog(null, "Amount could only include digits");
                        return;
                    }
                }
            }
            try(Connection conn = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem", "root", "Nitzan101")){
                Statement s = conn.createStatement();
                String query1 = "select amount from register3 where form = '"+ formNumber +"'";
                ResultSet rs = s.executeQuery(query1);
                if (rs.next()){
                    amount = rs.getLong("amount");
                }
                long total = amount - toSubtract;
                if (total < 0){
                    JOptionPane.showMessageDialog(null, "Not enough money. Your current balance is " + amount);
                    return;
                }
                String query2 = "update register3 set amount =" + total + " where form = "+ formNumber;
                s.execute(query2);
            }
            catch (Exception ex){
                ex.printStackTrace();
            }
            dispose();
            JOptionPane.showMessageDialog(null, toSubtract + "$ withdrew successfully");
        }
        new Transaction(formNumber);

    }

    public static void main(String[] args) {
        new Withdraw(3423);
    }
}

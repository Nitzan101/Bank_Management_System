package Transaction;

import Login.Login;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Transaction extends JFrame implements ActionListener {

    long formNumber;
    String name;
    JLabel imageLabel, welcomeLabel, titleLabel;
    JButton depositButton, withdrawButton, fastCashButton, miniStatementButton, pinChangeButton, balanceEnquiryButton, changeDetailsButton, exitButton;

    public Transaction(long formNumber) {

        this.formNumber = formNumber;
        setLayout(null);
        setSize(800,850);
        setLocation(340,0);
        getContentPane().setBackground(Color.WHITE);
        setTitle("ATM Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon i1 = new ImageIcon(getClass().getResource("/icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(800, 850, Image.SCALE_DEFAULT);
        ImageIcon image = new ImageIcon(i2);
        imageLabel = new JLabel(image);
        imageLabel.setBounds(0,0,800,850);
        add(imageLabel);

        try(Connection conn = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem", "root", "Nitzan101")){
            Statement s = conn.createStatement();
            ResultSet rs = s.executeQuery("select fullName from register1 where form = " + formNumber);
            if(rs.next()){
                name = rs.getString("fullName");
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
        welcomeLabel = new JLabel("Welcome " + name + "!");
        welcomeLabel.setBounds(190,270,400,30);
        welcomeLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        welcomeLabel.setForeground(Color.WHITE);
        imageLabel.add(welcomeLabel);

        titleLabel = new JLabel("Please select your Transaction");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setBounds(150,270,400,100);
        titleLabel.setForeground(Color.WHITE);
        imageLabel.add(titleLabel);

        depositButton = new JButton("Deposit");
        depositButton.setFont(new Font("Arial", Font.BOLD, 16));
        depositButton.setBackground(Color.WHITE);
        depositButton.setForeground(Color.BLACK);
        depositButton.setBounds(145, 393, 140, 28);
        depositButton.addActionListener(this);
        imageLabel.add(depositButton);

        withdrawButton = new JButton("Cash Withdraw");
        withdrawButton.setFont(new Font("Arial", Font.BOLD, 14));
        withdrawButton.setBackground(Color.WHITE);
        withdrawButton.setForeground(Color.BLACK);
        withdrawButton.setBounds(312, 393, 140, 28);
        withdrawButton.addActionListener(this);
        imageLabel.add(withdrawButton);

        fastCashButton = new JButton("Fast Cash");
        fastCashButton.setFont(new Font("Arial", Font.BOLD, 16));
        fastCashButton.setBackground(Color.WHITE);
        fastCashButton.setForeground(Color.BLACK);
        fastCashButton.setBounds(145, 425, 140, 28);
        fastCashButton.addActionListener(this);
        imageLabel.add(fastCashButton);

        miniStatementButton = new JButton("Mini Statement");
        miniStatementButton.setFont(new Font("Arial", Font.BOLD, 14));
        miniStatementButton.setBackground(Color.WHITE);
        miniStatementButton.setForeground(Color.BLACK);
        miniStatementButton.setBounds(312, 425, 140, 28);
        miniStatementButton.addActionListener(this);
        imageLabel.add(miniStatementButton);

        pinChangeButton = new JButton("Pin Change");
        pinChangeButton.setFont(new Font("Arial", Font.BOLD, 16));
        pinChangeButton.setBackground(Color.WHITE);
        pinChangeButton.setForeground(Color.BLACK);
        pinChangeButton.setBounds(145, 458, 140, 28);
        pinChangeButton.addActionListener(this);
        imageLabel.add(pinChangeButton);

        balanceEnquiryButton = new JButton("Balance Enquiry");
        balanceEnquiryButton.setFont(new Font("Arial", Font.BOLD, 13));
        balanceEnquiryButton.setBackground(Color.WHITE);
        balanceEnquiryButton.setForeground(Color.BLACK);
        balanceEnquiryButton.setBounds(312, 458, 140, 28);
        balanceEnquiryButton.addActionListener(this);
        imageLabel.add(balanceEnquiryButton);

        changeDetailsButton = new JButton("Change Details");
        changeDetailsButton.setFont(new Font("Arial", Font.BOLD, 14));
        changeDetailsButton.setBackground(Color.WHITE);
        changeDetailsButton.setForeground(Color.BLACK);
        changeDetailsButton.setBounds(145, 491, 140, 28);
        changeDetailsButton.addActionListener(this);
        imageLabel.add(changeDetailsButton);

        exitButton = new JButton("Exit");
        exitButton.setFont(new Font("Arial", Font.BOLD, 16));
        exitButton.setBackground(Color.WHITE);
        exitButton.setForeground(Color.BLACK);
        exitButton.setBounds(312, 491, 140, 28);
        exitButton.addActionListener(this);
        imageLabel.add(exitButton);


        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        dispose();
        if (source == depositButton) new Deposit(formNumber);
        else if (source == withdrawButton) new Withdraw(formNumber);
        else if (source == fastCashButton);
        else if (source == miniStatementButton);
        else if (source == pinChangeButton) new ChangePin(formNumber);
        else if (source == balanceEnquiryButton) new BalanceEnquiry(formNumber);
        else if (source == changeDetailsButton) new ChangeDetails(formNumber);
        else if (source == exitButton) new Login();
    }

    public static void main(String[] args) {
        new Transaction(3423);
    }
}

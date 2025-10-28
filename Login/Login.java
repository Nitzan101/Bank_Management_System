package Login;

import Register.Register1;
import Transaction.Transaction;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Login extends JFrame implements ActionListener {

    JLabel titleLabel, cardNumLabel, pinLabel, errorLabel;
    JButton loginButton, clearButton, registerButton;
    JTextField cardNumTextField;
    JPasswordField pinTextField;

    public Login(){
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/logo.png"));
        Image i2 = i1.getImage().getScaledInstance(150, 150, Image.SCALE_DEFAULT);
        ImageIcon logoIcon = new ImageIcon(i2);

        JLabel logoLabel = new JLabel(logoIcon);
        logoLabel.setBounds(40, 10, 100, 100);
        add(logoLabel);

        setTitle("AutoMated Teller Machine");
        setSize(600, 500);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocation(250, 100);

        getContentPane().setBackground(Color.WHITE);

        titleLabel = new JLabel("Welcome to ATM!");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 40));
        titleLabel.setBounds(180, 10, 500, 100);
        add(titleLabel);

        cardNumLabel = new JLabel("Card Number:");
        cardNumLabel.setFont(new Font("Arial", Font.BOLD, 30));
        cardNumLabel.setBounds(70, 150, 300, 30);
        add(cardNumLabel);

        pinLabel = new JLabel("Pin:");
        pinLabel.setFont(new Font("Arial", Font.BOLD, 30));
        pinLabel.setBounds(70, 200, 300, 30);
        add(pinLabel);

        errorLabel = new JLabel("Invalid Card Number or Pin");
        errorLabel.setFont(new Font("Verdana", Font.PLAIN, 15));
        errorLabel.setForeground(Color.RED);
        errorLabel.setBounds(180, 240, 400, 50);
        errorLabel.setVisible(false);
        add(errorLabel);

        cardNumTextField = new JTextField();
        cardNumTextField.setBounds(300, 150, 250, 30);
        add(cardNumTextField);

        pinTextField = new JPasswordField();
        pinTextField.setBounds(300, 200, 250, 30);
        add(pinTextField);

        loginButton = new JButton("Login");
        loginButton.setBounds(120, 300, 180, 50);
        loginButton.setFont(new Font("Arial", Font.BOLD, 30));
        loginButton.setBackground(Color.BLACK);
        loginButton.setForeground(Color.WHITE);
        loginButton.addActionListener(this);
        add(loginButton);

        clearButton = new JButton("Clean");
        clearButton.setBounds(310, 300, 180, 50);
        clearButton.setFont(new Font("Arial", Font.BOLD, 30));
        clearButton.setBackground(Color.BLACK);
        clearButton.setForeground(Color.WHITE);
        clearButton.addActionListener(this);
        add(clearButton);

        registerButton = new JButton("Register");
        registerButton.setBounds(120, 360, 370, 50);
        registerButton.setFont(new Font("Arial", Font.BOLD, 30));
        registerButton.setBackground(Color.BLACK);
        registerButton.setForeground(Color.WHITE);
        registerButton.addActionListener(this);
        add(registerButton);

       setVisible(true);
       SwingUtilities.updateComponentTreeUI(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            try(Connection conn = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem", "root", "Nitzan101")){
                String cardNum = cardNumTextField.getText();
                String pin = pinTextField.getText();
//                if (cardNum.length() != 16 || pin.length() != 4) {
//                    throw new RuntimeException();
//                }
                Statement s = conn.createStatement();
                String query = "select * from register3 where cardnumber = '" + cardNum + "' and pinnumber = '" + pin + "'";
                ResultSet rs = s.executeQuery(query);
                if(rs.next()){
                    long cardNumber = rs.getLong("form");
                    dispose();
                    new Transaction(cardNumber);
                }
                else{
                    errorLabel.setVisible(true);
                }
            }
            catch (Exception ex){
                errorLabel.setVisible(true);
            }
        }

        else if (e.getSource() == clearButton) {
            clear();
        }
        else if (e.getSource() == registerButton) {
            dispose();
            new Register1();
        }
    }

    private void clear(){
        cardNumTextField.setText("");
        pinTextField.setText("");
    }

    public static void main(String[] args) {
        new Login();
    }
}
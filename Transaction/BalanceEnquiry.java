package Transaction;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class BalanceEnquiry extends JFrame implements ActionListener {

    long formNumber;
    JLabel imageLabel, titleLabel, balanceLabel;
    JButton backButton;

    public BalanceEnquiry(long formNumber) {

        this.formNumber = formNumber;
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setTitle("Change Pin");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 850);
        setLocation(340, 0);

        ImageIcon i1 = new ImageIcon(getClass().getResource("/icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(800, 850, Image.SCALE_DEFAULT);
        ImageIcon image = new ImageIcon(i2);
        imageLabel = new JLabel(image);
        imageLabel.setBounds(0,0,800,850);
        add(imageLabel);

        titleLabel = new JLabel("Your current balance is:");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setBounds(180,260,400,50);
        titleLabel.setForeground(Color.WHITE);
        imageLabel.add(titleLabel);
         String amount = "";
        try(Connection conn = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem", "root", "Nitzan101")){
            Statement s = conn.createStatement();
            String query = "select amount from register3 where form = '"+ formNumber +"'";
            ResultSet rs = s.executeQuery(query);
            if (rs.next()) {
                amount = rs.getString("amount");
            }
        }
        catch(Exception ex){
            ex.printStackTrace();
        }
        for (int i = 3; i < amount.length(); i = i + 4) {
            amount = amount.substring(0, amount.length() - i) + "," + amount.substring(amount.length() - i);
        }
        balanceLabel = new JLabel(amount + "$");
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 22));
        balanceLabel.setBounds(210, 350, 250, 50);
        balanceLabel.setForeground(Color.WHITE);
        imageLabel.add(balanceLabel);

        backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 16));
        backButton.setBounds(250, 450, 80, 40);
        backButton.setBackground(Color.RED);
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(this);
        imageLabel.add(backButton);

        setVisible(true);
        SwingUtilities.updateComponentTreeUI(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton) {
            dispose();
            new Transaction(formNumber);
        }
    }

    public static void main(String[] args) {
        new BalanceEnquiry(3423);
    }

}

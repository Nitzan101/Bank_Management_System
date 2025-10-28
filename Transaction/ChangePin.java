package Transaction;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class ChangePin extends JFrame implements ActionListener {

    long formNumber;
    JLabel imageLabel, titleLabel, pinLabel, verifyLabel, errorLabel;
    JPasswordField pinField, verifyField;
    JButton backButton, submitButton;

    public ChangePin(long formNumber) {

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

        titleLabel = new JLabel("Please enter your new pin");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setBounds(160,260,400,50);
        titleLabel.setForeground(Color.WHITE);
        imageLabel.add(titleLabel);

        pinLabel = new JLabel("Pin");
        pinLabel.setFont(new Font("Arial", Font.BOLD, 16));
        pinLabel.setBounds(150, 310, 50, 50);
        pinLabel.setForeground(Color.WHITE);
        imageLabel.add(pinLabel);

        pinField = new JPasswordField();
        pinField.setFont(new Font("Arial", Font.PLAIN, 16));
        pinField.setBounds(240, 320, 100, 30);
        imageLabel.add(pinField);

        verifyLabel = new JLabel("Verify");
        verifyLabel.setFont(new Font("Arial", Font.BOLD, 16));
        verifyLabel.setBounds(150, 360, 50, 50);
        verifyLabel.setForeground(Color.WHITE);
        imageLabel.add(verifyLabel);

        verifyField = new JPasswordField();
        verifyField.setFont(new Font("Arial", Font.PLAIN, 16));
        verifyField.setBounds(240, 370, 100, 30);
        imageLabel.add(verifyField);

        backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 16));
        backButton.setBounds(170, 450, 80, 40);
        backButton.setBackground(Color.RED);
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(this);
        imageLabel.add(backButton);

        submitButton = new JButton("Submit");
        submitButton.setFont(new Font("Arial", Font.BOLD, 16));
        submitButton.setBounds(300, 450, 100, 40);
        submitButton.setBackground(Color.GREEN);
        submitButton.setForeground(Color.WHITE);
        submitButton.addActionListener(this);
        imageLabel.add(submitButton);

        errorLabel = new JLabel("");
        errorLabel.setFont(new Font("Arial", Font.BOLD, 16));
        errorLabel.setBounds(150, 360, 250, 30);
        errorLabel.setForeground(Color.RED);
        imageLabel.add(errorLabel);

        setVisible(true);
        SwingUtilities.updateComponentTreeUI(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton) {
            dispose();
            new Transaction(formNumber);
        }
        else if (e.getSource() == submitButton) {
            String pin  = pinField.getText();
            String verify = verifyField.getText();
            if (pin.length() != 4){
                errorLabel.setText("Pin must be 4 digits");
            }
            else try{
                Integer.parseInt(pin);
                if (!pin.equals(verify)){
                    errorLabel.setText("Pin not match verify");
                }
                else{
                    try(Connection conn = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem", "root", "Nitzan101")){
                        Statement s = conn.createStatement();
                        String query = "Update register3 set pinnumber = '" + pin + "' where form = '" + formNumber + "'";
                        s.execute(query);
                        dispose();
                        JOptionPane.showMessageDialog(null, "Pin has been changed successfully");
                        new Transaction(formNumber);
                    }
                    catch (Exception ex){
                        ex.printStackTrace();
                    }
                }
            }
            catch (NumberFormatException ex){
                errorLabel.setText("Pin must include only digits");
            }
        }
    }

    public static void main(String[] args) {
        new ChangePin(3423);
    }

}

package Register;

import Login.Login;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Register2 extends JFrame implements ActionListener {

    JLabel page2Label;
    JLabel religionLabel, categoryLabel, incomeLabel, educationalLabel, qualificationLabel;
    JLabel occupationLabel, SeniorCityLabel, exAccLabel;
    JRadioButton yes1Button, no1Button, yes2Button, no2Button;
    JComboBox religionBox, categoryBox, incomeBox, educationalBox, occupationBox;
    JButton nextButton, cancelButton;
    long formNumber;
    String religion, category, income, education, occupation;
    String seniorCity, existingAcc;

    public Register2(long formNumber) {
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
                        Register2.this,
                        "Are you sure you want to exit?",
                        "Confirm Exit",
                        JOptionPane.YES_NO_OPTION
                );

                if (result == JOptionPane.YES_OPTION) {
                    try(Connection conn = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem", "root", "Nitzan101")){
                        Statement s = conn.createStatement();
                        String query1 = "Delete from register1 where form = '" + formNumber + "'";
                        s.execute(query1);
                    }
                    catch(SQLException ex) {
                        throw new RuntimeException(ex);
                    }
                    System.exit(0);
                }
            }
        });

        this.formNumber = formNumber;

        page2Label = new JLabel("Page 2: Additional Details");
        page2Label.setFont(new Font("Serif", Font.BOLD, 20));
        page2Label.setBounds(300, 50, 800, 100);
        add(page2Label);

        religionLabel = new JLabel("Religion:");
        religionLabel.setFont(new Font("Arial", Font.BOLD, 18));
        religionLabel.setBounds(80, 120, 200, 30);
        add(religionLabel);

        religionBox = new JComboBox(new String[] {"Austria", "Belgium", "Brazil", "Canada", "France", "Germany",
                "Greece", "Hungary", "India", "Ireland", "Israel", "Italy", "Spain", "Sweden", "United States", "Other"});
        religionBox.setFont(new Font("Arial", Font.PLAIN, 18));
        religionBox.setBounds(300, 120, 200, 30);
        religionBox.setSelectedItem("Israel");
        add(religionBox);

        categoryLabel = new JLabel("Category:");
        categoryLabel.setFont(new Font("Arial", Font.BOLD, 18));
        categoryLabel.setBounds(80, 170, 200, 30);
        add(categoryLabel);

        categoryBox = new JComboBox(new String[] {"General", "SC", "ST", "OBC", "EWS", "Business", "Student", "Other"});
        categoryBox.setFont(new Font("Arial", Font.PLAIN, 18));
        categoryBox.setBounds(300, 170, 200, 30);
        add(categoryBox);

        incomeLabel = new JLabel("Income:");
        incomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        incomeLabel.setBounds(80, 220, 200, 30);
        add(incomeLabel);

        incomeBox = new JComboBox(new String[] {"0-2,500 $", "2,500-5,000 $", "5,000-7,500 $", "7,500-10,000 $", "10,000+ $"});
        incomeBox.setFont(new Font("Arial", Font.PLAIN, 18));
        incomeBox.setBounds(300, 220, 200, 30);
        add(incomeBox);

        educationalLabel = new JLabel("<html>Educational<br>Qualification:</html>");
        educationalLabel.setFont(new Font("Arial", Font.BOLD, 18));
        educationalLabel.setBounds(80, 260, 200, 100);
        add(educationalLabel);

        educationalBox = new JComboBox(new String[] {"Non-Graduation", "Graduation", "Post-Graduation", "Doctorate"});
        educationalBox.setFont(new Font("Arial", Font.PLAIN, 16));
        educationalBox.setBounds(300, 290, 200, 30);
        add(educationalBox);

        occupationLabel = new JLabel("Occupation:");
        occupationLabel.setFont(new Font("Arial", Font.BOLD, 18));
        occupationLabel.setBounds(80, 370, 200, 30);
        add(occupationLabel);

        occupationBox = new JComboBox(new String[] {"Salaried", "Self-Employed", "Business", "Student", "Retired", "Unemployed"});
        occupationBox.setFont(new Font("Arial", Font.PLAIN, 16));
        occupationBox.setBounds(300, 370, 200, 30);
        add(occupationBox);

        SeniorCityLabel = new JLabel("<html>Senior Citizen<br> (60+ years old)</html>:");
        SeniorCityLabel.setFont(new Font("Arial", Font.BOLD, 18));
        SeniorCityLabel.setBounds(80, 420, 200, 50);
        add(SeniorCityLabel);

        yes1Button = new JRadioButton("Yes");
        yes1Button.setFont(new Font("Arial", Font.BOLD, 16));
        yes1Button.setBounds(300, 420, 100, 30);
        yes1Button.setBackground(Color.WHITE);
        add(yes1Button);
        no1Button = new JRadioButton("No");
        no1Button.setFont(new Font("Arial", Font.BOLD, 16));
        no1Button.setBounds(400, 420, 100, 30);
        no1Button.setBackground(Color.WHITE);
        add(no1Button);

        ButtonGroup seniorButtonGroup = new ButtonGroup();
        seniorButtonGroup.add(yes1Button);
        seniorButtonGroup.add(no1Button);

        no1Button.setSelected(true);

        exAccLabel = new JLabel("Existing Account:");
        exAccLabel.setFont(new Font("Arial", Font.BOLD, 18));
        exAccLabel.setBounds(80, 490, 200, 30);
        add(exAccLabel);

        yes2Button = new JRadioButton("Yes");
        yes2Button.setFont(new Font("Arial", Font.BOLD, 16));
        yes2Button.setBounds(300, 490, 100, 30);
        yes2Button.setBackground(Color.WHITE);
        add(yes2Button);
        no2Button = new JRadioButton("No");
        no2Button.setFont(new Font("Arial", Font.BOLD, 16));
        no2Button.setBounds(400, 490, 100, 30);
        no2Button.setBackground(Color.WHITE);
        add(no2Button);

        ButtonGroup exAccButtonGroup = new ButtonGroup();
        exAccButtonGroup.add(yes2Button);
        exAccButtonGroup.add(no2Button);

        no2Button.setSelected(true);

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
            religion = religionBox.getSelectedItem().toString();
            category = categoryBox.getSelectedItem().toString();
            income = incomeBox.getSelectedItem().toString();
            education = educationalBox.getSelectedItem().toString();
            occupation = occupationBox.getSelectedItem().toString();
            seniorCity = "Yes";
            if (no1Button.isSelected()) seniorCity = "No";
            existingAcc = "Yes";
            if (no2Button.isSelected()) existingAcc = "No";

            try(Connection conn = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem", "root", "Nitzan101")){
                Statement s = conn.createStatement();
//                String deleteQuery = "drop table if exists register2";
//                s.execute(deleteQuery);
                String query1 = "create table if not exists register2 (" +
                        "form BIGINT primary key," +
                        "religion varchar(50)," +
                        "category varchar(50)," +
                        "income varchar(50)," +
                        "education varchar(50)," +
                        "occupation varchar(50)," +
                        "seniorCitizen varchar(50)," +
                        "existingAccount varchar(50))";
                s.execute(query1);

                String query2 = "insert into register2 values ("+ formNumber + ", '" + religion + "', '" +
                        category + "', '" + income + "', '" + education + "', '" + occupation + "', '" +
                        seniorCity + "', '" + existingAcc  + "')";
                s.execute(query2);
            }
            catch(SQLException ex){
                throw new RuntimeException(ex);
            }
            dispose();
            new Register3(formNumber);
        }
        else if (e.getSource() == cancelButton){
            try(Connection conn = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem", "root", "Nitzan101")){
                Statement s = conn.createStatement();
                String query1 = "Delete from register1 where form = '" + formNumber + "'";
                s.execute(query1);
                dispose();
                new Login();
            }
            catch(SQLException ex) {
                throw new RuntimeException(ex);
            }
        }
    }

    public static void main(String[] args) {
        new Register2(153);
    }
}


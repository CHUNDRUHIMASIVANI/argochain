package com.agrochain.ui;
import com.agrochain.ui.Dashboard;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.sql.*;
import com.agrochain.database.DBConnection;



public class LoginPage extends JFrame implements ActionListener {
    
	
	
    JLabel userLabel, passLabel;
    JTextField userField;
    JPasswordField passField;
    JButton loginButton;

    public LoginPage() {

        setTitle("AgroChain Login");

        setSize(400, 300);

        setLayout(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 50, 100, 30);
        add(userLabel);

        userField = new JTextField();
        userField.setBounds(150, 50, 150, 30);
        add(userField);

        passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 100, 100, 30);
        add(passLabel);
        
        
        passField = new JPasswordField();
        passField.setBounds(150, 100, 150, 30);
        add(passField);

        loginButton = new JButton("Login");
        loginButton.setBounds(150, 160, 100, 30);
        loginButton.addActionListener(this);
        add(loginButton);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String username = userField.getText();

        String password = String.valueOf(passField.getPassword());

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setString(1, username);

            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if(rs.next()) {

            	JOptionPane.showMessageDialog(
            	        this,
            	        "Login Successful!"
            	);

            	dispose();

            	new Dashboard();
            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Username or Password"
                );

            }

        } catch(Exception ex) {

            System.out.println(ex.getMessage());

        }
    }

        public static void main(String[] args) {

        new LoginPage();

    }
}

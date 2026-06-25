package com.agrochain.ui;
import com.agrochain.ui.FarmerManagement;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.SwingConstants;
import com.agrochain.ui.DeliveryManagement;
import com.agrochain.ui.CropManagement;
import com.agrochain.database.DBConnection;


public class Dashboard extends JFrame implements ActionListener {

	
	JLabel statsLabel;
    JButton farmerButton;
    JButton cropButton;
    JButton deliveryButton;
    JButton analyticsButton;
    JButton logoutButton;
    JButton dsaButton;

    
    public Dashboard() {

        setTitle("AgroChain Dashboard");

        setSize(600, 400);

        setLayout(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel titleLabel = new JLabel(
                "AgroChain Management System",
                SwingConstants.CENTER
        );

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        titleLabel.setBounds(0, 40, 900, 40);

        add(titleLabel);
        
        
        
        statsLabel = new JLabel(
                "Farmers: 0     Crops: 0     Deliveries: 0",
                SwingConstants.CENTER
        );

        statsLabel.setBounds(0, 150, 900, 30);

        statsLabel.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        add(statsLabel);
        
        farmerButton = new JButton("Farmer Management");
        farmerButton.setBounds(300, 220, 250, 45);
        farmerButton.setFocusPainted(false); farmerButton.addActionListener(this);
        add(farmerButton);

        cropButton = new JButton("Crop Management");
        cropButton.setBounds(300, 280, 250, 45);
        cropButton.addActionListener(this);
        add(cropButton);

        deliveryButton = new JButton("Delivery Management");
        deliveryButton.setBounds(300, 340, 250, 45);
        deliveryButton.addActionListener(this);
        add(deliveryButton);

        analyticsButton = new JButton("Analytics");
        analyticsButton.setBounds(300, 400, 250, 45);
        analyticsButton.addActionListener(this);
        add(analyticsButton);

        logoutButton = new JButton("Logout");
        logoutButton.setBounds(300, 580, 250, 45);
        logoutButton.addActionListener(this);
        add(logoutButton);
        
        dsaButton = new JButton("DSA Algorithms");
        dsaButton.setBounds(300, 520, 250, 45);
        dsaButton.addActionListener(this);
        add(dsaButton);

        setLocationRelativeTo(null);
        
        loadStatistics();

        setTitle("AgroChain Dashboard");

        setSize(750, 750);

        setLayout(null);  
        
        setVisible(true);
            }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == farmerButton) {

        	dispose();

        	new FarmerManagement();
        }

        if(e.getSource() == cropButton) {

            dispose();

            new CropManagement();

        }

        

        if(e.getSource() == deliveryButton) {

            dispose();

            new DeliveryManagement();

        }
        
        if(e.getSource() == analyticsButton) {

            JOptionPane.showMessageDialog(
                    this,
                    "Analytics Module Opening..."
            );

        }

        if(e.getSource() == logoutButton) {

            dispose();

            new LoginPage();

        }
        
        if(e.getSource() == dsaButton) {

            dispose();

            new DSAAlgorithms();

        }
    }

    public static void main(String[] args) {

        new Dashboard();

    }
    
    public void loadStatistics() {

        try {

            Connection con =
                    DBConnection.getConnection();

            int farmers = 0;
            int crops = 0;
            int deliveries = 0;

            Statement st1 =
                    con.createStatement();

            ResultSet rs1 =
                    st1.executeQuery(
                            "SELECT COUNT(*) FROM farmers"
                    );

            if(rs1.next()) {

                farmers = rs1.getInt(1);

            }

            Statement st2 =
                    con.createStatement();

            ResultSet rs2 =
                    st2.executeQuery(
                            "SELECT COUNT(*) FROM crops"
                    );

            if(rs2.next()) {

                crops = rs2.getInt(1);

            }

            Statement st3 =
                    con.createStatement();

            ResultSet rs3 =
                    st3.executeQuery(
                            "SELECT COUNT(*) FROM deliveries"
                    );

            if(rs3.next()) {

                deliveries = rs3.getInt(1);

                
            }

            statsLabel.setText(
                    "Farmers: " + farmers +
                    "     Crops: " + crops +
                    "     Deliveries: " + deliveries
            );

        } catch(Exception e) {

            System.out.println(e.getMessage());

        }
    }
}
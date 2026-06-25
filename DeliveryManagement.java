package com.agrochain.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.agrochain.database.DBConnection;

import java.awt.event.*;
import java.sql.*;

public class DeliveryManagement extends JFrame implements ActionListener {

    JLabel sourceLabel, destinationLabel, distanceLabel;

    JTextField sourceField, destinationField, distanceField;

    JButton addButton, loadButton, backButton;

    JTable deliveryTable;

    DefaultTableModel tableModel;

    public DeliveryManagement() {

        setTitle("Delivery Management");

        setSize(850, 500);

        setLayout(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        sourceLabel = new JLabel("Source:");
        sourceLabel.setBounds(30, 30, 120, 30);
        add(sourceLabel);

        sourceField = new JTextField();
        sourceField.setBounds(150, 30, 180, 30);
        add(sourceField);

        destinationLabel = new JLabel("Destination:");
        destinationLabel.setBounds(30, 80, 120, 30);
        add(destinationLabel);

        destinationField = new JTextField();
        destinationField.setBounds(150, 80, 180, 30);
        add(destinationField);

        distanceLabel = new JLabel("Distance:");
        distanceLabel.setBounds(30, 130, 120, 30);
        add(distanceLabel);

        distanceField = new JTextField();
        distanceField.setBounds(150, 130, 180, 30);
        add(distanceField);

        addButton = new JButton("Add Route");
        addButton.setBounds(50, 220, 130, 40);
        addButton.addActionListener(this);
        add(addButton);

        loadButton = new JButton("Load Routes");
        loadButton.setBounds(200, 220, 140, 40);
        loadButton.addActionListener(this);
        add(loadButton);
        
        backButton = new JButton("Back");
        backButton.setBounds(30, 380, 100, 40);
        backButton.addActionListener(this);
        add(backButton);

        tableModel = new DefaultTableModel();

        tableModel.addColumn("ID");
        tableModel.addColumn("Source");
        tableModel.addColumn("Destination");
        tableModel.addColumn("Distance");

        deliveryTable = new JTable(tableModel);

        JScrollPane scrollPane =
                new JScrollPane(deliveryTable);

        scrollPane.setBounds(380, 30, 420, 350);

        add(scrollPane);

        setLocationRelativeTo(null);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == addButton) {

            addRoute();

        }

        if(e.getSource() == loadButton) {

            loadRoutes();

        }
        
        if(e.getSource() == backButton) {

            dispose();

            new Dashboard();

        }
    }

    public void addRoute() {

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "INSERT INTO deliveries(source,destination,distance) VALUES(?,?,?)";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setString(
                    1,
                    sourceField.getText()
            );

            pst.setString(
                    2,
                    destinationField.getText()
            );

            pst.setDouble(
                    3,
                    Double.parseDouble(
                            distanceField.getText()
                    )
            );

            pst.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Route Added Successfully!"
            );

            sourceField.setText("");
            destinationField.setText("");
            distanceField.setText("");

            loadRoutes();

        } catch(Exception ex) {

            System.out.println(ex.getMessage());

        }
    }

    public void loadRoutes() {

        try {

            tableModel.setRowCount(0);

            Connection con =
                    DBConnection.getConnection();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(
                            "SELECT * FROM deliveries"
                    );

            while(rs.next()) {

                tableModel.addRow(new Object[] {

                        rs.getInt("delivery_id"),

                        rs.getString("source"),

                        rs.getString("destination"),

                        rs.getDouble("distance")
                });
            }

        } catch(Exception ex) {

            System.out.println(ex.getMessage());

        }
    }

    public static void main(String[] args) {

        new DeliveryManagement();

    }
}
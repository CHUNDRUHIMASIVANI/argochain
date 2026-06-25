package com.agrochain.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import com.agrochain.ui.Dashboard;
import com.agrochain.database.DBConnection;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class FarmerManagement extends JFrame implements ActionListener {

	JLabel nameLabel, villageLabel, phoneLabel;

	JTextField nameField, villageField, phoneField, searchField;

	JButton addButton, loadButton, deleteButton, updateButton, searchButton, backButton;
	
	

	JTable farmerTable;

	DefaultTableModel tableModel;
    public FarmerManagement() {

        setTitle("Farmer Management");

        setSize(700, 500);

        setLayout(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Labels

        nameLabel = new JLabel("Farmer Name:");
        nameLabel.setBounds(30, 30, 120, 30);
        add(nameLabel);

        villageLabel = new JLabel("Village:");
        villageLabel.setBounds(30, 80, 120, 30);
        add(villageLabel);

        phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(30, 130, 120, 30);
        add(phoneLabel);
        
        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setBounds(30, 170, 120, 30);
        add(searchLabel);

        searchField = new JTextField();
        searchField.setBounds(150, 170, 180, 30);
        add(searchField);
        
        backButton = new JButton("Back");

        backButton.setBounds(30, 380, 100, 40);

        backButton.addActionListener(this);

        add(backButton);
        // Text Fields

        nameField = new JTextField();
        nameField.setBounds(150, 30, 180, 30);
        add(nameField);

        villageField = new JTextField();
        villageField.setBounds(150, 80, 180, 30);
        add(villageField);

        phoneField = new JTextField();
        phoneField.setBounds(150, 130, 180, 30);
        add(phoneField);

        // Buttons

        addButton = new JButton("Add Farmer");
        addButton.setBounds(50, 200, 130, 40);
        addButton.addActionListener(this);
        add(addButton);

        loadButton = new JButton("Load Farmers");
        loadButton.setBounds(200, 200, 140, 40);
        loadButton.addActionListener(this);
        add(loadButton);

        deleteButton = new JButton("Delete Farmer");
        deleteButton.setBounds(50, 260, 140, 40);
        deleteButton.addActionListener(this);
        add(deleteButton);

        updateButton = new JButton("Update Farmer");
        updateButton.setBounds(200, 260, 140, 40);
        updateButton.addActionListener(this);
        add(updateButton);
        
        searchButton = new JButton("Search Farmer");
        searchButton.setBounds(120, 320, 160, 40);
        searchButton.addActionListener(this);
        add(searchButton);

        // Table

        tableModel = new DefaultTableModel();

        tableModel.addColumn("ID");
        tableModel.addColumn("Name");
        tableModel.addColumn("Village");
        tableModel.addColumn("Phone");

        farmerTable = new JTable(tableModel);

        JScrollPane scrollPane =
                new JScrollPane(farmerTable);

        scrollPane.setBounds(370, 30, 280, 350);

        add(scrollPane);

        // Table Click Event

        farmerTable.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {

                int row = farmerTable.getSelectedRow();

                nameField.setText(
                        tableModel.getValueAt(row, 1).toString()
                );

                villageField.setText(
                        tableModel.getValueAt(row, 2).toString()
                );

                phoneField.setText(
                        tableModel.getValueAt(row, 3).toString()
                );
            }
        });

        setLocationRelativeTo(null);

        setVisible(true);
    }

    // Button Actions

    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == addButton) {

            addFarmer();
        }

        if(e.getSource() == loadButton) {

            loadFarmers();
        }

        if(e.getSource() == deleteButton) {

            deleteFarmer();
        }

        if(e.getSource() == updateButton) {

            updateFarmer();
        }
        
        if(e.getSource() == searchButton) {

            searchFarmer();

        }
        
        if(e.getSource() == backButton) {

            dispose();

            new Dashboard();

        }
    }

    // Add Farmer

    public void addFarmer() {

        String name = nameField.getText();

        String village = villageField.getText();

        String phone = phoneField.getText();

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "INSERT INTO farmers(name,village,phone) VALUES(?,?,?)";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setString(1, name);

            pst.setString(2, village);

            pst.setString(3, phone);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Farmer Added Successfully!"
            );

            nameField.setText("");

            villageField.setText("");

            phoneField.setText("");

            loadFarmers();

        } catch(Exception ex) {

            System.out.println(ex.getMessage());
        }
    }

    // Load Farmers

    public void loadFarmers() {

        try {

            tableModel.setRowCount(0);

            Connection con =
                    DBConnection.getConnection();

            String query = "SELECT * FROM farmers";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while(rs.next()) {

                tableModel.addRow(new Object[] {

                        rs.getInt("farmer_id"),

                        rs.getString("name"),

                        rs.getString("village"),

                        rs.getString("phone")
                });
            }

        } catch(Exception ex) {

            System.out.println(ex.getMessage());
        }
    }

    // Delete Farmer

    public void deleteFarmer() {

        int selectedRow = farmerTable.getSelectedRow();

        if(selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please Select a Farmer"
            );

            return;
        }

        int farmerId =
                (int) tableModel.getValueAt(selectedRow, 0);

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "DELETE FROM farmers WHERE farmer_id=?";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setInt(1, farmerId);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Farmer Deleted Successfully!"
            );

            loadFarmers();

        } catch(Exception ex) {

            System.out.println(ex.getMessage());
        }
    }

    // Update Farmer

    public void updateFarmer() {

        int selectedRow = farmerTable.getSelectedRow();

        if(selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please Select a Farmer"
            );

            return;
        }

        int farmerId =
                (int) tableModel.getValueAt(selectedRow, 0);

        String name = nameField.getText();

        String village = villageField.getText();

        String phone = phoneField.getText();

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "UPDATE farmers SET name=?, village=?, phone=? WHERE farmer_id=?";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setString(1, name);

            pst.setString(2, village);

            pst.setString(3, phone);

            pst.setInt(4, farmerId);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Farmer Updated Successfully!"
            );

            loadFarmers();

        } catch(Exception ex) {

            System.out.println(ex.getMessage());
        }
    }

    
    public void searchFarmer() {

        String searchText = searchField.getText();

        try {

            tableModel.setRowCount(0);

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "SELECT * FROM farmers WHERE name LIKE ?";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setString(1, "%" + searchText + "%");

            ResultSet rs = pst.executeQuery();

            while(rs.next()) {

                tableModel.addRow(new Object[] {

                        rs.getInt("farmer_id"),

                        rs.getString("name"),

                        rs.getString("village"),

                        rs.getString("phone")
                });
            }

        } catch(Exception ex) {

            System.out.println(ex.getMessage());

        }
    }
    // Main Method

    public static void main(String[] args) {

        new FarmerManagement();
    }
}
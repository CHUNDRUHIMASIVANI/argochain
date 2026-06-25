package com.agrochain.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.agrochain.database.DBConnection;

import java.awt.event.*;
import java.sql.*;

public class CropManagement extends JFrame implements ActionListener {

    JLabel cropNameLabel, quantityLabel, priceLabel, farmerIdLabel;

    JTextField cropNameField, quantityField, priceField, farmerIdField, searchField;

    JButton addButton, loadButton, searchButton, deleteButton, updateButton, backButton;

    JTable cropTable;

    DefaultTableModel tableModel;

    public CropManagement() {

        setTitle("Crop Management");

        setSize(850, 550);

        setLayout(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        cropNameLabel = new JLabel("Crop Name:");
        cropNameLabel.setBounds(30, 30, 120, 30);
        add(cropNameLabel);

        cropNameField = new JTextField();
        cropNameField.setBounds(150, 30, 180, 30);
        add(cropNameField);

        quantityLabel = new JLabel("Quantity:");
        quantityLabel.setBounds(30, 80, 120, 30);
        add(quantityLabel);

        quantityField = new JTextField();
        quantityField.setBounds(150, 80, 180, 30);
        add(quantityField);

        priceLabel = new JLabel("Price:");
        priceLabel.setBounds(30, 130, 120, 30);
        add(priceLabel);

        priceField = new JTextField();
        priceField.setBounds(150, 130, 180, 30);
        add(priceField);

        farmerIdLabel = new JLabel("Farmer ID:");
        farmerIdLabel.setBounds(30, 180, 120, 30);
        add(farmerIdLabel);

        farmerIdField = new JTextField();
        farmerIdField.setBounds(150, 180, 180, 30);
        add(farmerIdField);

        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setBounds(30, 230, 120, 30);
        add(searchLabel);

        searchField = new JTextField();
        searchField.setBounds(150, 230, 180, 30);
        add(searchField);

        addButton = new JButton("Add Crop");
        addButton.setBounds(30, 380, 150, 40);
        addButton.addActionListener(this);
        add(addButton);

        loadButton = new JButton("Load Crops");
        loadButton.setBounds(200, 380, 150, 40);
        loadButton.addActionListener(this);
        add(loadButton);

        searchButton = new JButton("Search Crop");
        searchButton.setBounds(110, 500, 160, 40);
        searchButton.addActionListener(this);
        add(searchButton);
        
        deleteButton = new JButton("Delete Crop");
        deleteButton.setBounds(30, 440, 150, 40);
        deleteButton.addActionListener(this);
        add(deleteButton);
        
        updateButton = new JButton("Update Crop");
        updateButton.setBounds(200, 440, 150, 40);
        updateButton.addActionListener(this);
        add(updateButton);
        
        backButton = new JButton("Back");
        backButton.setBounds(30, 560, 120, 40);
        backButton.addActionListener(this);
        add(backButton);

        tableModel = new DefaultTableModel();

        tableModel.addColumn("ID");
        tableModel.addColumn("Crop Name");
        tableModel.addColumn("Quantity");
        tableModel.addColumn("Price");
        tableModel.addColumn("Farmer ID");

        cropTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(cropTable);

        scrollPane.setBounds(380, 30, 430, 430);

        add(scrollPane);

        setLocationRelativeTo(null);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == addButton) {

            addCrop();

        }

        if(e.getSource() == loadButton) {

            loadCrops();

        }

        if(e.getSource() == searchButton) {

            searchCrop();

        }
        
        if(e.getSource() == deleteButton) {

            deleteCrop();

        }
        
        if(e.getSource() == updateButton) {

            updateCrop();

        }
        
        if(e.getSource() == backButton) {

            dispose();

            new Dashboard();

        }
    }

    public void addCrop() {

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "INSERT INTO crops(crop_name,quantity,price,farmer_id) VALUES(?,?,?,?)";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setString(1, cropNameField.getText());

            pst.setInt(2,
                    Integer.parseInt(quantityField.getText()));

            pst.setDouble(3,
                    Double.parseDouble(priceField.getText()));

            pst.setInt(4,
                    Integer.parseInt(farmerIdField.getText()));

            pst.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Crop Added Successfully!"
            );

            loadCrops();

        } catch(Exception ex) {

            System.out.println(ex.getMessage());

        }
    }

    public void loadCrops() {

        try {

            tableModel.setRowCount(0);

            Connection con =
                    DBConnection.getConnection();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM crops");

            while(rs.next()) {

                tableModel.addRow(new Object[] {

                        rs.getInt("crop_id"),

                        rs.getString("crop_name"),

                        rs.getInt("quantity"),

                        rs.getDouble("price"),

                        rs.getInt("farmer_id")
                });
            }

        } catch(Exception ex) {

            System.out.println(ex.getMessage());

        }
    }

    public void searchCrop() {

        try {

            tableModel.setRowCount(0);

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "SELECT * FROM crops WHERE crop_name LIKE ?";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setString(1,
                    "%" + searchField.getText() + "%");

            ResultSet rs =
                    pst.executeQuery();

            while(rs.next()) {

                tableModel.addRow(new Object[] {

                        rs.getInt("crop_id"),

                        rs.getString("crop_name"),

                        rs.getInt("quantity"),

                        rs.getDouble("price"),

                        rs.getInt("farmer_id")
                });
            }

        } catch(Exception ex) {

            System.out.println(ex.getMessage());

        }
    }
    
    public void deleteCrop() {

        int selectedRow = cropTable.getSelectedRow();

        if(selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please Select a Crop"
            );

            return;
        }

        int cropId =
                (int) tableModel.getValueAt(selectedRow, 0);

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "DELETE FROM crops WHERE crop_id=?";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setInt(1, cropId);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Crop Deleted Successfully!"
            );

            loadCrops();

        } catch(Exception ex) {

            System.out.println(ex.getMessage());

        }
    }
    
    public void updateCrop() {

        int selectedRow = cropTable.getSelectedRow();

        if(selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please Select a Crop"
            );

            return;
        }

        int cropId =
                (int) tableModel.getValueAt(selectedRow, 0);

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "UPDATE crops SET crop_name=?, quantity=?, price=?, farmer_id=? WHERE crop_id=?";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setString(
                    1,
                    cropNameField.getText()
            );

            pst.setInt(
                    2,
                    Integer.parseInt(
                            quantityField.getText()
                    )
            );

            pst.setDouble(
                    3,
                    Double.parseDouble(
                            priceField.getText()
                    )
            );

            pst.setInt(
                    4,
                    Integer.parseInt(
                            farmerIdField.getText()
                    )
            );

            pst.setInt(
                    5,
                    cropId
            );

            pst.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Crop Updated Successfully!"
            );

            loadCrops();

        } catch(Exception ex) {

            System.out.println(ex.getMessage());

        }
    }

    public static void main(String[] args) {

        new CropManagement();

    }
}
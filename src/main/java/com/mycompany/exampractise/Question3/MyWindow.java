/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exampractise.Question3;
//My Imports
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

/**
 *
 * @author hopef
 */
// Class that handles the GUI and all logic
class MyWindow extends JFrame implements ActionListener {

    private JComboBox<String> cmbStartLocation, cmbEndLocation, cmbTravelBy;
    private DefaultListModel<String> listModel;
    private JList<String> lstTravelInfo;
    private JButton btnSubmit;
    private final String FILE_NAME = "travel.txt";

    public MyWindow() {
        setTitle("Travel Information Capture");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        String[] locations = {"Cape Town", "Durban", "Port Elizabeth"};
        String[] travelTypes = {"Airplane", "Train"};

        cmbStartLocation = new JComboBox<>(locations);
        cmbEndLocation = new JComboBox<>(locations);
        cmbTravelBy = new JComboBox<>(travelTypes);

        inputPanel.add(new JLabel("Start Location:"));
        inputPanel.add(cmbStartLocation);
        inputPanel.add(new JLabel("End Location:"));
        inputPanel.add(cmbEndLocation);
        inputPanel.add(new JLabel("Travel By:"));
        inputPanel.add(cmbTravelBy);

        btnSubmit = new JButton("Submit");
        btnSubmit.addActionListener(this);
        inputPanel.add(btnSubmit);

        add(inputPanel, BorderLayout.NORTH);

        // List box
        listModel = new DefaultListModel<>();
        lstTravelInfo = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(lstTravelInfo);
        add(scrollPane, BorderLayout.CENTER);

        // Load existing travel data
        loadDataFromFile();

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String start = cmbStartLocation.getSelectedItem().toString();
        String end = cmbEndLocation.getSelectedItem().toString();
        String travelBy = cmbTravelBy.getSelectedItem().toString();

        if (start.equals(end)) {
            JOptionPane.showMessageDialog(this, "Start and End location cannot be the same!", 
                                          "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String travelInfo = "From: " + start + " To: " + end + " By: " + travelBy;

        saveToFile(start, end, travelBy);
        listModel.addElement(travelInfo);
    }

    private void saveToFile(String start, String end, String travelBy) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(start + "," + end + "," + travelBy);
            writer.newLine();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving travel info: " + ex.getMessage(),
                                          "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadDataFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String travelInfo = "From: " + parts[0] + " To: " + parts[1] + " By: " + parts[2];
                    listModel.addElement(travelInfo);
                }
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error loading travel info: " + ex.getMessage(),
                                          "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

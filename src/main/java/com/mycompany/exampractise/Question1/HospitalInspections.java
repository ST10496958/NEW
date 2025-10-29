/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exampractise.Question1;

//My Imports
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
/**
 *
 * @author hopef
 */
public class HospitalInspections extends JFrame implements ActionListener 
{
    // GUI Components
    private JTextField txtHospitalName, txtLocation;
    private JComboBox<String> cmbYears;
    private JTextArea txtDisplay;
    private JButton btnSave, btnPrint, btnClear;

    // Data storage
    private String[] hospitalData = new String[5];
    private int count = 0;

    public HospitalInspections() 
    {
        setTitle("Hospital Inspections");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // ===== Menu Bar =====
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);

        JMenu toolsMenu = new JMenu("Tools");
        JMenuItem saveItem = new JMenuItem("Save Inspection");
        JMenuItem printItem = new JMenuItem("Print Inspections");
        JMenuItem clearItem = new JMenuItem("Clear Controls");
        saveItem.addActionListener(this);
        printItem.addActionListener(this);
        clearItem.addActionListener(this);
        toolsMenu.add(saveItem);
        toolsMenu.add(printItem);
        toolsMenu.add(clearItem);

        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);
        setJMenuBar(menuBar);

        // ===== Form Labels and Fields =====
        add(new JLabel("Hospital Name:"));
        txtHospitalName = new JTextField(20);
        add(txtHospitalName);

        add(new JLabel("Hospital Location:"));
        txtLocation = new JTextField(20);
        add(txtLocation);

        add(new JLabel("Years since inspection:"));
        cmbYears = new JComboBox<>(new String[]{"1 Year", "2 Years", "3 Years", "4 Years", "5 Years"});
        add(cmbYears);

        // ===== Buttons =====
        btnSave = new JButton("SAVE");
        btnPrint = new JButton("PRINT");
        btnClear = new JButton("CLEAR");

        btnSave.addActionListener(this);
        btnPrint.addActionListener(this);
        btnClear.addActionListener(this);

        add(btnSave);
        add(btnPrint);
        add(btnClear);

        // ===== Display Area =====
        txtDisplay = new JTextArea(10,30);
        txtDisplay.setEditable(false);
        add(new JScrollPane(txtDisplay));

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) 
    {
        Object source = e.getSource();

        if (source == btnSave || (source instanceof JMenuItem 
                && ((JMenuItem) source).getText().equals("Save Inspection"))) 
        {
            saveInspection();
        } 
        else if (source == btnPrint || (source instanceof JMenuItem 
                && ((JMenuItem) source).getText().equals("Print Inspections"))) 
        {
            printInspections();
        } 
        else if (source == btnClear || (source instanceof JMenuItem 
                && ((JMenuItem) source).getText().equals("Clear Controls"))) 
        {
            clearControls();
        }
    }

    private void saveInspection() 
    {
        if (count < 5) {
            String name = txtHospitalName.getText().trim();
            String location = txtLocation.getText().trim();
            String years = (String) cmbYears.getSelectedItem();

            if (!name.isEmpty() && !location.isEmpty()) 
            {
                hospitalData[count] = "Hospital: " + name +
                        ", Location: " + location + 
                        ", Years since inspection: " + years;
                count++;
                JOptionPane.showMessageDialog(this, "Hospital inspection saved!");
            }
            else 
            {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            }
        } 
        else 
        {
            JOptionPane.showMessageDialog(this, "Maximum of 5 records reached!");
        }
    }

    private void printInspections() 
    {
        txtDisplay.setText("");
        for (int i = 0; i < count; i++) 
        {
            txtDisplay.append(hospitalData[i] + "\n");
        }
    }

    private void clearControls() 
    {
        txtHospitalName.setText("");
        txtLocation.setText("");
        cmbYears.setSelectedIndex(0);
        txtDisplay.setText("");
    }
    public static void main(String[] args) 
     {
        new HospitalInspections();
    }

}

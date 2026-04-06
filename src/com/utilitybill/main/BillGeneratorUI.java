package com.utilitybill.main;

import com.utilitybill.model.UtilityBill;
import com.utilitybill.util.InputValidator;

import javax.swing.*;
import java.awt.*;


public class BillGeneratorUI {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(BillGeneratorUI::createUI);
    }

    private static void createUI() {
        JFrame frame = new JFrame("Utility Bill Generator");
        frame.setSize(450, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Components
        JTextField nameField = new JTextField();
        JTextField prevField = new JTextField();
        JTextField currField = new JTextField();

        JButton generateBtn = new JButton("Generate Bill");
        JButton clearBtn = new JButton("Clear");

        JTextArea outputArea = new JTextArea(10, 30);
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane scrollPane = new JScrollPane(outputArea);

        // Layout
        addComponent(panel, gbc, new JLabel("Customer Name:"), 0, 0);
        addComponent(panel, gbc, nameField, 1, 0);

        addComponent(panel, gbc, new JLabel("Previous Reading:"), 0, 1);
        addComponent(panel, gbc, prevField, 1, 1);

        addComponent(panel, gbc, new JLabel("Current Reading:"), 0, 2);
        addComponent(panel, gbc, currField, 1, 2);

        addComponent(panel, gbc, generateBtn, 0, 3);
        addComponent(panel, gbc, clearBtn, 1, 3);

        gbc.gridwidth = 2;
        addComponent(panel, gbc, scrollPane, 0, 4);

        // Button Actions
        generateBtn.addActionListener(e -> {
            String name = nameField.getText();

            if (!InputValidator.isValidName(name)) {
                showError(outputArea, "Please enter a valid customer name.");
                return;
            }

            try {
                int prev = Integer.parseInt(prevField.getText().trim());
                int curr = Integer.parseInt(currField.getText().trim());

                if (!InputValidator.isValidReading(prev, curr)) {
                    showError(outputArea, "Invalid meter readings. Check values.");
                    return;
                }

                UtilityBill bill = new UtilityBill(name, prev, curr);
                bill.calculateTotal();

                outputArea.setText(bill.generateReceipt());

            } catch (NumberFormatException ex) {
                showError(outputArea, "Meter readings must be numeric values.");
            }
        });

        clearBtn.addActionListener(e -> {
            nameField.setText("");
            prevField.setText("");
            currField.setText("");
            outputArea.setText("");
        });

        frame.add(panel);
        frame.setVisible(true);
    }

    private static void addComponent(JPanel panel, GridBagConstraints gbc,
                                     Component component, int x, int y) {
        gbc.gridx = x;
        gbc.gridy = y;
        panel.add(component, gbc);
    }

    private static void showError(JTextArea area, String message) {
        area.setText("❌ ERROR: " + message);
    }
}
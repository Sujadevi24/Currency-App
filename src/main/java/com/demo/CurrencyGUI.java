package com.demo;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CurrencyGUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Currency Converter");
        frame.setSize(420, 300);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel("Enter Amount:");
        label.setBounds(40, 40, 120, 25);

        JTextField amountField = new JTextField();
        amountField.setBounds(170, 40, 150, 25);

        String[] options = {
                "INR to USD", "USD to INR",
                "INR to EURO", "EURO to INR",
                "USD to EURO", "EURO to USD"
        };

        JComboBox<String> combo = new JComboBox<>(options);
        combo.setBounds(120, 90, 180, 25);

        JButton convertBtn = new JButton("Convert");
        convertBtn.setBounds(140, 130, 120, 30);

        JLabel result = new JLabel("Result: ");
        result.setBounds(120, 180, 200, 25);

        frame.add(label);
        frame.add(amountField);
        frame.add(combo);
        frame.add(convertBtn);
        frame.add(result);

        frame.setVisible(true);

        CurrencyConverter converter = new CurrencyConverter();

        convertBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double amount = Double.parseDouble(amountField.getText());
                    String selected = (String) combo.getSelectedItem();

                    double res = 0;

                    switch (selected) {
                        case "INR to USD":
                            res = converter.inrToUsd(amount);
                            break;
                        case "USD to INR":
                            res = converter.usdToInr(amount);
                            break;
                        case "INR to EURO":
                            res = converter.inrToEuro(amount);
                            break;
                        case "EURO to INR":
                            res = converter.euroToInr(amount);
                            break;
                        case "USD to EURO":
                            res = converter.usdToEuro(amount);
                            break;
                        case "EURO to USD":
                            res = converter.euroToUsd(amount);
                            break;
                    }

                    result.setText("Result: " + String.format("%.2f", res));

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Enter a valid number!");
                }
            }
        });
    }
}
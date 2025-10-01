package com.bank;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegistrationForm extends JFrame {
    private JTextField accountNumberField;
    private JTextField nameField;
    private JTextField balanceField;
    private JButton registerButton;
    private JButton backButton;

    public RegistrationForm() {
        setTitle("Account Registration");
        setSize(300, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Account Number:"));
        accountNumberField = new JTextField();
        panel.add(accountNumberField);

        panel.add(new JLabel("Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Initial Balance:"));
        balanceField = new JTextField();
        panel.add(balanceField);

        registerButton = new JButton("Register");
        backButton = new JButton("Back");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(registerButton);
        buttonPanel.add(backButton);

        add(panel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registerAccount();
            }
        });

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    private void registerAccount() {
        String accountNumber = accountNumberField.getText().trim();
        String name = nameField.getText().trim();
        String balanceText = balanceField.getText().trim();

        if (accountNumber.isEmpty() || name.isEmpty() || balanceText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        try {
            double balance = Double.parseDouble(balanceText);
            if (balance < 0) {
                JOptionPane.showMessageDialog(this, "Initial balance cannot be negative.");
                return;
            }

            Account account = new Account(accountNumber, name, balance);
            AccountDAO dao = new AccountDAO();

            if (dao.accountExists(accountNumber)) {
                JOptionPane.showMessageDialog(this, "Account number already exists.");
                return;
            }

            if (dao.createAccount(account)) {
                JOptionPane.showMessageDialog(this, "Account registered successfully!");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to register account.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid balance amount.");
        }
    }
}

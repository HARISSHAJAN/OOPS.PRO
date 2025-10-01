package com.bank;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DepositForm extends JFrame {
    private JTextField accountNumberField;
    private JTextField amountField;
    private JButton depositButton;
    private JButton backButton;

    public DepositForm() {
        setTitle("Deposit Money");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Account Number:"));
        accountNumberField = new JTextField();
        panel.add(accountNumberField);

        panel.add(new JLabel("Deposit Amount:"));
        amountField = new JTextField();
        panel.add(amountField);

        depositButton = new JButton("Deposit");
        backButton = new JButton("Back");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(depositButton);
        buttonPanel.add(backButton);

        add(panel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        depositButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                depositMoney();
            }
        });

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    private void depositMoney() {
        String accountNumber = accountNumberField.getText().trim();
        String amountText = amountField.getText().trim();

        if (accountNumber.isEmpty() || amountText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        try {
            double amount = Double.parseDouble(amountText);
            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Deposit amount must be positive.");
                return;
            }

            AccountDAO dao = new AccountDAO();

            if (!dao.accountExists(accountNumber)) {
                JOptionPane.showMessageDialog(this, "Account not found.");
                return;
            }

            if (dao.deposit(accountNumber, amount)) {
                JOptionPane.showMessageDialog(this, "Deposit successful!");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Deposit failed.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid amount.");
        }
    }
}

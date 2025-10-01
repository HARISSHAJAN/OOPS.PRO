package com.bank;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class WithdrawalForm extends JFrame {
    private JTextField accountNumberField;
    private JTextField amountField;
    private JButton withdrawButton;
    private JButton backButton;

    public WithdrawalForm() {
        setTitle("Withdraw Money");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Account Number:"));
        accountNumberField = new JTextField();
        panel.add(accountNumberField);

        panel.add(new JLabel("Withdrawal Amount:"));
        amountField = new JTextField();
        panel.add(amountField);

        withdrawButton = new JButton("Withdraw");
        backButton = new JButton("Back");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(withdrawButton);
        buttonPanel.add(backButton);

        add(panel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        withdrawButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                withdrawMoney();
            }
        });

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    private void withdrawMoney() {
        String accountNumber = accountNumberField.getText().trim();
        String amountText = amountField.getText().trim();

        if (accountNumber.isEmpty() || amountText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        try {
            double amount = Double.parseDouble(amountText);
            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Withdrawal amount must be positive.");
                return;
            }

            AccountDAO dao = new AccountDAO();

            if (!dao.accountExists(accountNumber)) {
                JOptionPane.showMessageDialog(this, "Account not found.");
                return;
            }

            double currentBalance = dao.getBalance(accountNumber);
            if (currentBalance < amount) {
                JOptionPane.showMessageDialog(this, "Insufficient balance. Current balance: $" + currentBalance);
                return;
            }

            if (dao.withdraw(accountNumber, amount)) {
                JOptionPane.showMessageDialog(this, "Withdrawal successful!");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Withdrawal failed.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid amount.");
        }
    }
}

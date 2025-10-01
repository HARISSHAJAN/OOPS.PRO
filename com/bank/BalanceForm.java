package com.bank;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BalanceForm extends JFrame {
    private JTextField accountNumberField;
    private JButton checkButton;
    private JButton backButton;

    public BalanceForm() {
        setTitle("Check Balance");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Account Number:"));
        accountNumberField = new JTextField();
        panel.add(accountNumberField);

        checkButton = new JButton("Check Balance");
        backButton = new JButton("Back");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(checkButton);
        buttonPanel.add(backButton);

        add(panel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        checkButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                checkBalance();
            }
        });

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    private void checkBalance() {
        String accountNumber = accountNumberField.getText().trim();

        if (accountNumber.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter account number.");
            return;
        }

        AccountDAO dao = new AccountDAO();

        if (!dao.accountExists(accountNumber)) {
            JOptionPane.showMessageDialog(this, "Account not found.");
            return;
        }

        double balance = dao.getBalance(accountNumber);
        JOptionPane.showMessageDialog(this, "Current Balance: $" + balance);
    }
}

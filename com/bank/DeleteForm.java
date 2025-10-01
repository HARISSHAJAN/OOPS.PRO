package com.bank;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DeleteForm extends JFrame {
    private JTextField accountNumberField;
    private JButton deleteButton;
    private JButton backButton;

    public DeleteForm() {
        setTitle("Delete Account");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Account Number:"));
        accountNumberField = new JTextField();
        panel.add(accountNumberField);

        deleteButton = new JButton("Delete Account");
        backButton = new JButton("Back");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(deleteButton);
        buttonPanel.add(backButton);

        add(panel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteAccount();
            }
        });

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    private void deleteAccount() {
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

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this account?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (dao.deleteAccount(accountNumber)) {
                JOptionPane.showMessageDialog(this, "Account deleted successfully.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete account.");
            }
        }
    }
}

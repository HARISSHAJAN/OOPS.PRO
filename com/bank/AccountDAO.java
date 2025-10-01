package com.bank;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountDAO {
    private Connection connection;

    public AccountDAO() {
        this.connection = DBConnection.getConnection();
    }

    // Create: Register new account
    public boolean createAccount(Account account) {
        String sql = "INSERT INTO accounts (accountNumber, name, balance) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, account.getAccountNumber());
            stmt.setString(2, account.getName());
            stmt.setDouble(3, account.getBalance());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Read: Check balance
    public double getBalance(String accountNumber) {
        String sql = "SELECT balance FROM accounts WHERE accountNumber = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, accountNumber);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getDouble("balance");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1; // Account not found
    }

    // Update: Deposit money
    public boolean deposit(String accountNumber, double amount) {
        String sql = "UPDATE accounts SET balance = balance + ? WHERE accountNumber = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setDouble(1, amount);
            stmt.setString(2, accountNumber);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Update: Withdraw money
    public boolean withdraw(String accountNumber, double amount) {
        double currentBalance = getBalance(accountNumber);
        if (currentBalance >= amount) {
            String sql = "UPDATE accounts SET balance = balance - ? WHERE accountNumber = ?";
            try (PreparedStatement stmt = connection.prepareStatement(sql)) {
                stmt.setDouble(1, amount);
                stmt.setString(2, accountNumber);
                return stmt.executeUpdate() > 0;
            } catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
        }
        return false; // Insufficient balance
    }

    // Delete: Delete account
    public boolean deleteAccount(String accountNumber) {
        String sql = "DELETE FROM accounts WHERE accountNumber = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, accountNumber);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Check if account exists
    public boolean accountExists(String accountNumber) {
        String sql = "SELECT COUNT(*) FROM accounts WHERE accountNumber = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, accountNumber);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}

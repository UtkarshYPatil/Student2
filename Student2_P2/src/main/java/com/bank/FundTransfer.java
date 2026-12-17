package com.bank;

import com.bank.db.DBConnection;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class FundTransfer {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Sender account no   : ");
            int from = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Receiver account no : ");
            int to = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Amount              : ");
            BigDecimal amount = new BigDecimal(sc.nextLine().trim());

            transfer(from, to, amount);
            showBalance(from);
            showBalance(to);
        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numbers.");
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    static void transfer(int from, int to, BigDecimal amount) throws SQLException {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Transaction FAILED: amount must be positive.");
            return;
        }
        if (from == to) {
            System.out.println("Transaction FAILED: sender and receiver must be different.");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {
            // from here on nothing is saved until commit()
            con.setAutoCommit(false);
            try {
                BigDecimal senderBalance = getBalance(con, from);
                if (senderBalance == null) throw new IllegalStateException("sender account " + from + " does not exist");
                if (getBalance(con, to) == null) throw new IllegalStateException("receiver account " + to + " does not exist");
                if (senderBalance.compareTo(amount) < 0) throw new IllegalStateException("insufficient balance");

                updateBalance(con, from, amount.negate());
                updateBalance(con, to, amount);
                try (PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO transactions (from_acc, to_acc, amount) VALUES (?, ?, ?)")) {
                    ps.setInt(1, from);
                    ps.setInt(2, to);
                    ps.setBigDecimal(3, amount);
                    ps.executeUpdate();
                }

                con.commit();
                System.out.println("Transaction SUCCESSFUL: " + amount + " transferred from " + from + " to " + to);
            } catch (IllegalStateException | SQLException e) {
                // undo every change made since setAutoCommit(false)
                con.rollback();
                System.out.println("Transaction FAILED and rolled back: " + e.getMessage());
            }
        }
    }

    // FOR UPDATE locks the row so two transfers cannot use the same balance at once
    private static BigDecimal getBalance(Connection con, int accNo) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement("SELECT balance FROM accounts WHERE acc_no = ? FOR UPDATE")) {
            ps.setInt(1, accNo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getBigDecimal("balance") : null;
            }
        }
    }

    private static void updateBalance(Connection con, int accNo, BigDecimal change) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement("UPDATE accounts SET balance = balance + ? WHERE acc_no = ?")) {
            ps.setBigDecimal(1, change);
            ps.setInt(2, accNo);
            ps.executeUpdate();
        }
    }

    private static void showBalance(int accNo) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT holder_name, balance FROM accounts WHERE acc_no = ?")) {
            ps.setInt(1, accNo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Account " + accNo + " (" + rs.getString("holder_name") + ") balance: " + rs.getBigDecimal("balance"));
                }
            }
        }
    }
}

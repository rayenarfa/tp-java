package service;

import db.Database;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

public final class AtmService {

    private AtmService() {
    }

    private static boolean pinOk(String pin) {
        return pin != null && pin.matches("\\d{4}");
    }

    public static boolean register(String username, String password, String pin) {
        try (Connection c = Database.connect()) {
            PreparedStatement ps = c.prepareStatement(
                    "INSERT INTO users(username,password,pin) VALUES(?,?,?)");
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, pin);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    public static User login(String username, String password) {
        try (Connection c = Database.connect()) {
            PreparedStatement ps = c.prepareStatement(
                    "SELECT * FROM users WHERE username=? AND password=?");
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                User u = new User();
                u.id = rs.getInt("id");
                u.username = rs.getString("username");
                u.pin = rs.getString("pin");
                u.balance = rs.getDouble("balance");
                return u;
            }
        } catch (SQLException ignored) {
        }
        return null;
    }

    public static User getUserById(int id) {
        try (Connection c = Database.connect()) {
            PreparedStatement ps = c.prepareStatement(
                    "SELECT id,username,pin,balance FROM users WHERE id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                User u = new User();
                u.id = rs.getInt("id");
                u.username = rs.getString("username");
                u.pin = rs.getString("pin");
                u.balance = rs.getDouble("balance");
                return u;
            }
        } catch (SQLException ignored) {
        }
        return null;
    }

    public static boolean deposit(User u, double amount, String enteredPin) {
        if (u == null || amount <= 0 || !pinOk(enteredPin)) {
            return false;
        }
        try (Connection c = Database.connect()) {
            c.setAutoCommit(false);
            PreparedStatement ps = c.prepareStatement(
                    "UPDATE users SET balance = balance + ? WHERE id=? AND pin=?");
            ps.setDouble(1, amount);
            ps.setInt(2, u.id);
            ps.setString(3, enteredPin);
            if (ps.executeUpdate() != 1) {
                c.rollback();
                return false;
            }
            insertLog(c, u.id, "deposit", amount);
            c.commit();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean withdraw(User u, double amount, String enteredPin) {
        if (u == null || amount <= 0 || !pinOk(enteredPin)) {
            return false;
        }
        try (Connection c = Database.connect()) {
            c.setAutoCommit(false);
            PreparedStatement ps = c.prepareStatement(
                    "UPDATE users SET balance = balance - ? WHERE id=? AND pin=? AND balance >= ?");
            ps.setDouble(1, amount);
            ps.setInt(2, u.id);
            ps.setString(3, enteredPin);
            ps.setDouble(4, amount);
            if (ps.executeUpdate() != 1) {
                c.rollback();
                return false;
            }
            insertLog(c, u.id, "withdraw", -amount);
            c.commit();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /** Changes PIN without verifying the old PIN (same behavior as atm-simulator). */
    public static boolean changePin(User u, String newPin) {
        if (u == null || !pinOk(newPin)) {
            return false;
        }
        try (Connection c = Database.connect()) {
            c.setAutoCommit(false);
            PreparedStatement ps = c.prepareStatement("UPDATE users SET pin=? WHERE id=?");
            ps.setString(1, newPin);
            ps.setInt(2, u.id);
            if (ps.executeUpdate() != 1) {
                c.rollback();
                return false;
            }
            insertLog(c, u.id, "change_pin", 0);
            c.commit();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void printLogsForUser(int userId) {
        String sql = "SELECT action, amount, time FROM logs WHERE user_id=? ORDER BY id";
        try (Connection c = Database.connect()) {
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            boolean any = false;
            while (rs.next()) {
                any = true;
                System.out.println(rs.getString("action") + " | amount=" + rs.getDouble("amount")
                        + " | " + rs.getString("time"));
            }
            if (!any) {
                System.out.println("(no transactions yet)");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void insertLog(Connection c, int userId, String action, double amount)
            throws SQLException {
        PreparedStatement log = c.prepareStatement(
                "INSERT INTO logs(user_id,action,amount,time) VALUES(?,?,?,?)");
        log.setInt(1, userId);
        log.setString(2, action);
        log.setDouble(3, amount);
        log.setString(4, LocalDateTime.now().toString());
        log.executeUpdate();
    }
}

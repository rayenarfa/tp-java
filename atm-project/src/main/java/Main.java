import db.Database;
import model.User;
import service.AtmService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Database.init();
        Scanner in = new Scanner(System.in);
        User session = null;

        while (true) {
            if (session == null) {
                System.out.println("\n--- ATM (text) ---");
                System.out.println("1 Register  2 Login  0 Exit");
                String choice = in.nextLine().trim();
                if ("0".equals(choice)) {
                    break;
                }
                if ("1".equals(choice)) {
                    System.out.print("username: ");
                    String u = in.nextLine().trim();
                    System.out.print("password: ");
                    String p = in.nextLine();
                    System.out.print("4-digit PIN: ");
                    String pin = in.nextLine().trim();
                    if (AtmService.register(u, p, pin)) {
                        System.out.println("Registered.");
                    } else {
                        System.out.println("Register failed (duplicate user or invalid PIN).");
                    }
                } else if ("2".equals(choice)) {
                    System.out.print("username: ");
                    String u = in.nextLine().trim();
                    System.out.print("password: ");
                    String p = in.nextLine();
                    session = AtmService.login(u, p);
                    if (session == null) {
                        System.out.println("Login failed.");
                    } else {
                        System.out.println("Hello, " + session.username + ".");
                    }
                }
            } else {
                session = AtmService.getUserById(session.id);
                if (session == null) {
                    System.out.println("Session invalid.");
                    break;
                }
                System.out.println("\nBalance: " + session.balance);
                System.out.println("1 Deposit  2 Withdraw  3 Change PIN  4 Logs  5 Logout");
                String choice = in.nextLine().trim();
                if ("5".equals(choice)) {
                    session = null;
                    System.out.println("Logged out.");
                    continue;
                }
                if ("1".equals(choice)) {
                    System.out.print("amount: ");
                    double amt = readDouble(in);
                    System.out.print("4-digit PIN: ");
                    String pin = in.nextLine().trim();
                    if (AtmService.deposit(session, amt, pin)) {
                        System.out.println("OK.");
                    } else {
                        System.out.println("Rejected (amount/PIN).");
                    }
                } else if ("2".equals(choice)) {
                    System.out.print("amount: ");
                    double amt = readDouble(in);
                    System.out.print("4-digit PIN: ");
                    String pin = in.nextLine().trim();
                    if (AtmService.withdraw(session, amt, pin)) {
                        System.out.println("OK.");
                    } else {
                        System.out.println("Rejected (amount/PIN/insufficient funds).");
                    }
                } else if ("3".equals(choice)) {
                    System.out.print("new 4-digit PIN: ");
                    String pin = in.nextLine().trim();
                    if (AtmService.changePin(session, pin)) {
                        session.pin = pin;
                        System.out.println("PIN updated.");
                    } else {
                        System.out.println("PIN change failed.");
                    }
                } else if ("4".equals(choice)) {
                    System.out.println("-- transaction log --");
                    AtmService.printLogsForUser(session.id);
                }
            }
        }
        in.close();
    }

    private static double readDouble(Scanner in) {
        try {
            return Double.parseDouble(in.nextLine().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}

package onlinebanking;
import javax.swing.JOptionPane;

public class OnlineBanking {

    public static void main(String[] args) {
        BankAccount account = BankAccount.loadFromFile();

        int attempts = 3;
        while (attempts > 0) {
            String inputPin = JOptionPane.showInputDialog(null, "Enter PIN:");
            if (inputPin == null) {
                JOptionPane.showMessageDialog(null, "Exiting...");
                System.exit(0);
            }
            if (account.verifyPin(inputPin)) {
                break;
            } else {
                attempts--;
                JOptionPane.showMessageDialog(null, "Incorrect PIN. Attempts left: " + attempts);
                if (attempts == 0) {
                    JOptionPane.showMessageDialog(null, "Too many failed attempts. Exiting...");
                    System.exit(0);
                }
            }
        }

        while (true) {
            String menu = "Choose an option:\n"
                    + "1. Deposit\n"
                    + "2. Withdraw\n"
                    + "3. Check Balance\n"
                    + "4. Apply Monthly Interest\n"
                    + "5. Change PIN\n"
                    + "6. Exit";

            String choiceStr = JOptionPane.showInputDialog(null, menu);
            if (choiceStr == null) {
                JOptionPane.showMessageDialog(null, "Exiting...");
                System.exit(0);
            }

            int choice;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    String depositStr = JOptionPane.showInputDialog(null, "Enter deposit amount:");
                    if (depositStr == null)
                        break;
                    try {
                        double amount = Double.parseDouble(depositStr);
                        if (amount <= 0) {
                            JOptionPane.showMessageDialog(null, "Amount must be positive.");
                            break;
                        }
                        account.deposit(amount);
                        JOptionPane.showMessageDialog(null,
                                "You deposited $" + amount + "\nYour new balance is $" + account.getBalance());
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Invalid amount! Please enter a valid number.");
                    }
                    break;

                case 2:
                    String withdrawStr = JOptionPane.showInputDialog(null, "Enter withdrawal amount:");
                    if (withdrawStr == null) break;
                    try {
                        double amount = Double.parseDouble(withdrawStr);
                        if (amount <= 0) {
                            JOptionPane.showMessageDialog(null, "Amount must be positive.");
                            break;
                        }
                        if (account.withdraw(amount)) {
                            JOptionPane.showMessageDialog(null,
                                    "You withdrew $" + amount + "\nYour new balance is $" + account.getBalance());
                        } else {
                            JOptionPane.showMessageDialog(null, "Insufficient funds!");
                        }
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Invalid amount! Please enter a valid number.");
                    }
                    break;

                case 3:
                    JOptionPane.showMessageDialog(null,
                            "Account Holder: " + account.accountHolder + "\nYour balance is $" + account.getBalance());
                    break;

                case 4:
                    account.applyMonthlyInterest();
                    JOptionPane.showMessageDialog(null,
                            "Monthly interest added.\nYour new balance is $" + account.getBalance());
                    break;

                case 5:
                    String currentPin = JOptionPane.showInputDialog(null, "Enter current PIN:");
                    if (currentPin == null) break;
                    if (account.verifyPin(currentPin)) {
                        String newPin = JOptionPane.showInputDialog(null, "Enter new PIN:");
                        if (newPin == null || newPin.isEmpty()) {
                            JOptionPane.showMessageDialog(null, "PIN cannot be empty.");
                        } else {
                            account.changePin(newPin);
                            JOptionPane.showMessageDialog(null, "PIN changed successfully.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Incorrect current PIN.");
                    }
                    break;

                case 6:
                    JOptionPane.showMessageDialog(null, "Exiting...");
                    System.exit(0);
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Invalid option! Try again.");
            }
        }
    }
}

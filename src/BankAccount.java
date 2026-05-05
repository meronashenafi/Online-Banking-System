package onlinebanking;
import java.io.*;

public class BankAccount implements Serializable {
    String accountHolder;
    double balance;
    String pin = "1234"; // Default PIN
    double interestRate = 0.02; // 2% monthly interest

    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = (balance > 0) ? balance : 1000; // Default balance set to 1000 if balance is not provided
    }

    public boolean verifyPin(String inputPin) {
        return this.pin != null && this.pin.equals(inputPin);
    }

    public void changePin(String newPin) {
        this.pin = newPin;
        saveToFile();
    }

    public void applyMonthlyInterest() {
        double interest = balance * interestRate;
        balance += interest;
        saveToFile();
    }

    public void deposit(double amount) {
        balance += amount;
        saveToFile();
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        } else {
            balance -= amount;
            saveToFile();
            return true;
        }
    }

    public double getBalance() {
        return balance;
    }

    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("bank_data.ser"))) {
            oos.writeObject(this);
        } catch (IOException e) {
            System.out.println("Error saving account data: " + e.getMessage());
        }
    }

    public static BankAccount loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("bank_data.ser"))) {
            return (BankAccount) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new BankAccount("Default User", 1000); // Ensure default balance of 1000
        }
    }
}

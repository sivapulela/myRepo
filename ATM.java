import java.util.Scanner;

public class ATM {

    private double balance = 5000; // Initial Balance

    // Deposit Method
    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Invalid deposit amount! Enter positive value.");
        }

        balance += amount;
        System.out.println("Deposit successful! Current balance: ₹" + balance);
    }

    // Withdraw Method
    public void withdraw(double amount) 
            throws InvalidAmountException, InsufficientBalanceException {

        if (amount <= 0) {
            throw new InvalidAmountException("Invalid withdrawal amount! Enter positive value.");
        }

        if (amount > balance) {
            throw new InsufficientBalanceException(
                    "Insufficient balance! Available balance: ₹" + balance);
        }

        balance -= amount;
        System.out.println("Withdrawal successful! Remaining balance: ₹" + balance);
    }

    // Check Balance
    public void checkBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }

    // Main Method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ATM atm = new ATM();
        int choice;

        System.out.println("======== Welcome to Java ATM ========");

        do {
            System.out.println("\nChoose an option:");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        atm.checkBalance();
                        break;

                    case 2:
                        System.out.print("Enter amount to deposit: ₹");
                        double depositAmount = sc.nextDouble();
                        atm.deposit(depositAmount);
                        break;

                    case 3:
                        System.out.print("Enter amount to withdraw: ₹");
                        double withdrawAmount = sc.nextDouble();
                        atm.withdraw(withdrawAmount);
                        break;

                    case 4:
                        System.out.println("Thank you for using the ATM!");
                        break;

                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            } 
            catch (InvalidAmountException | InsufficientBalanceException e) {
                System.out.println("Error: " + e.getMessage());
            } 
            catch (Exception e) {
                System.out.println("Unexpected Error: " + e.getMessage());
            }

        } while (choice != 4);

        sc.close();
        System.out.println("ATM session closed safely.");
    }
}

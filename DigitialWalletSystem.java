import java.util.Scanner;
public class DigitalWalletSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 1000;
        int choice;
        double amount;

        do {
            System.out.println("\n--- Digital Wallet ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    amount = sc.nextDouble();
                    balance += amount;
                    break;

                case 2:
                    System.out.print("Enter withdraw amount: ");
                    amount = sc.nextDouble();
                    if (amount <= balance) {
                        balance -= amount;
                    } else {
                        System.out.println("Insufficient balance");
                    }
                    break;

                case 3:
                    System.out.println("Balance = ₹" + balance);
                    break;
            }
        } while (choice != 4);

        sc.close();
    }
}

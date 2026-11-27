import java.util.Scanner;

class Account {
    int balance = 1000;

    void deposit(int amount) {
        balance = balance + amount;
        System.out.println("Amount deposited");
    }

    void withdraw(int amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount withdrawn");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    void displayBalance() {
        System.out.println("Balance = " + balance);
    }
}

 class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Account b = new Account();

        int choice;

        while (true) {

            choice = sc.nextInt();

            if (choice == 1) {
                int amount = sc.nextInt();
                b.deposit(amount);

            } else if (choice == 2) {
                int amount = sc.nextInt();
                b.withdraw(amount);

            } else if (choice == 3) {
                b.displayBalance();

            } else if (choice == 4) {
                System.out.println("Exit");
                break;

            } else {
                System.out.println("Invalid Choice");
            }
        }
    }
}
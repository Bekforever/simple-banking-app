import java.util.Scanner;

import static java.lang.System.in;

public class Main {
  static Scanner scanner = new Scanner(in);

  public static void main(String[] args) {

//    JAVA BANKING PROGRAM FOR BEGINNER

    double balance = 0;
    boolean isRunning = true;
    int choice;

    while (isRunning) {
      IO.println("***************");
      IO.println("BANKING PROGRAM");
      IO.println("***************");
      IO.println("1. Show balance");
      IO.println("2. Deposit");
      IO.println("3. Withdraw");
      IO.println("4. Exit");
      IO.println("***************");

      IO.print("Enter your choice (1-4): ");
      choice = scanner.nextInt();

      switch (choice) {
        case 1 -> showBalance(balance);
        case 2 -> balance += deposit();
        case 3 -> balance -= withdraw(balance);
        case 4 -> isRunning = false;
        default -> IO.println("INVALID CHOICE");
      }
    }

    IO.println("***********************************");
    IO.println("Thank you for using BANKING PROGRAM");
    IO.println("***********************************");

    scanner.close();
  }

  static void showBalance(double balance) {
    IO.println("***************");
    System.out.printf("$%.2f\n", balance);
  }

  static double deposit() {
    double amount;

    IO.print("Enter your deposit amount: ");
    amount = scanner.nextDouble();

    if (amount < 0) {
      IO.println("INVALID DEPOSIT");
      return 0;
    } else {
      return amount;
    }
  }

  static double withdraw(double balance) {
    double amount;
    IO.print("Enter your withdraw amount: ");
    amount = scanner.nextDouble();

    if (amount < 0) {
      IO.println("INVALID WITHDRAW");
      return 0;
    } else if (amount > balance) {
      IO.println("INSUFFICIENT FUNDS");
      return 0;
    } else {
      return amount;
    }
  }

}
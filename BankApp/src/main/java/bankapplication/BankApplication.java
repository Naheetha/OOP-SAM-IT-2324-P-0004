package bankapplication;

import java.util.Scanner;

public class BankApplication {
      public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double balance = 0;
        int choice;
        
        System.out.println("=== Welcome to NB Bank ===");
                while(true) {
        
            System.out.println("\nPlease choose an option:");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");
            
            choice = scanner.nextInt();
switch(choice) {
                case 1:
                 
                    System.out.print("\nEnter amount to deposit: ");
                    double depositAmount = scanner.nextDouble();
                    
                    if(depositAmount > 0) {
                        balance += depositAmount;
                        System.out.printf("Successfully deposited: $%.2f%n", depositAmount);
                             System.out.printf("New balance: $%.2f%n", balance);
                    } else {
                        System.out.println("Invalid amount! Please enter a positive value.");
                    }
                    break;
                    
                case 2:
                 
                    System.out.print("\nEnter amount to withdraw: ");
                    double withdrawAmount = scanner.nextDouble();
                        if(withdrawAmount > 0) {
                        if(withdrawAmount <= balance) {
                            balance -= withdrawAmount;
                            System.out.printf("Successfully withdrawn: $%.2f%n", withdrawAmount);
                            System.out.printf("New balance: $%.2f%n", balance);
                        } else {
                            System.out.println("Insufficient funds!");
                            System.out.printf("Current balance: $%.2f%n", balance);
                        }
                    } else {
                        System.out.println("Invalid amount! Please enter a positive value.");
                    }
                    break;
                    
   case 3:
                   
                    System.out.printf("\nYour current balance: $%.2f%n", balance);
                    break;
                    
                case 4:
                
                    System.out.println("\nThank you for banking with NB Bank!");
                    System.out.println("Have a nice day!");
                    scanner.close();
                    return;
                    
                default:
                    System.out.println("\nInvalid choice! Please select option 1-4 only.");                 
   break;
            }
        }
    }
}

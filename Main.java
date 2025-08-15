package bankAccount;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner scanner=new Scanner(System.in);
		
		System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Initial Balance: ");
        double initialBalance = scanner.nextDouble();
        scanner.nextLine(); 

        Account account = new Account(name, initialBalance);
        int choice;
        
        while(true) 
        {
        	System.out.println("--- Bank Menu ---");
            System.out.println("1.Deposit   \n2.Withdraw   \n3.Show Balance   \n4.Transaction History   \n5.Exit");
            System.out.println("Enter your choice: ");
            choice=scanner.nextInt();
            scanner.nextLine();
            
            switch(choice)
            {
               case 1:
            	   System.out.print("Enter amount to deposit: ");
                   double depositAmount = scanner.nextDouble();
                   scanner.nextLine();
                   account.deposit(depositAmount);
                   break;
               case 2:
                   System.out.print("Enter amount to withdraw: ");
                   double withdrawAmount = scanner.nextDouble();
                   scanner.nextLine();
                   account.withdraw(withdrawAmount);
                   break;
               case 3:
                   account.showBalance();
                   break;
               case 4:
                   account.showTransactions();
                   break;
               case 5:
                   System.out.println("End of the Program...Thank you!!");
                   System.exit(0);
               default:
				   System.out.println("Invalid choice!Enter the Valid choice"); 	    	      	             	
            }
        	
        }	
	}

}

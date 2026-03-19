package SYNTECXHUB;

import java.util.Scanner;

public class ATM {
    private int balance;
    private int pincode;

    public ATM(int initialBalance,int pincode) {
        this.balance = initialBalance;
        this.pincode = pincode;
    }

    public int getBalance() {
        return this.balance;
    }

    public boolean withdraw(int amount, int pin) {
    	if(pin !=this.pincode)
    		return false;
        if (amount > this.balance) {
            return false;
        }
        this.balance -= amount;
        return true;
    }

    public void deposit(int amount) {
        this.balance += amount;
    }
    public boolean transfer(int amount ,ATM recevier,int pin) {
    	if(pin !=this .pincode) {
    		return false;
    	}
    	boolean success = this.withdraw(amount, pin);
    	if(success) {
    		recevier.deposit(amount);
    		return true;
    	}else {
    		return false;
    	}
    	
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATM atm = new ATM(1000,1234);

        while (true) {
            System.out.println("\n1. View Balance");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Your Balance is: " + atm.getBalance());
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    int wdAmount = sc.nextInt();
                    boolean success = atm.withdraw(wdAmount,1234);

                    if (success) {
                        System.out.println("Withdraw successful");
                    } else {
                        System.out.println("Insufficient Balance");
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to deposit: ");
                    int dpAmount = sc.nextInt();
                    atm.deposit(dpAmount);
                    System.out.println("Deposit successful");
                    break;

                case 5:
                    System.out.println("Thanks for using ATM");
                    sc.close();   // ✅ Correct place
                    System.exit(0);
                    break;
                case 4:
                	System.out.println("Enter the amount to Transfer:");
                	int tsamount =sc.nextInt();
                	System.out.println("Enter the receiver pincode:");
                	int rpin =sc.nextInt();
                	ATM receiver = new ATM(0,rpin);
                	boolean  transfersuccess=atm.transfer(tsamount, receiver, rpin);
                	if(transfersuccess) {
                		System.out.println("TRANSFER SUCCESSFULL------");
                		
                	}else{
                		System.out.println("Invaild pin or insuffecient ballance");
                		
                	}
                	

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
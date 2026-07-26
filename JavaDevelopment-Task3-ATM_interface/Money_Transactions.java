// money flow in the bank account 

import java.util.ArrayList;
import java.util.Scanner;
class Money_Transactions {
    static Scanner input = new Scanner(System.in);


    // transaction history pending
    public void transactionHistory(RegisteredBank_Accounts user){
        ArrayList<String> transactionType = user.getTransactionType();
        ArrayList<Double> transactionAmount = user.getTransactionAmount();
        int i =0, j= 0;
        for(i = 0, j = 0; i < transactionType.size() && j < transactionAmount.size(); i++, j++){
                System.out.println("\nTransaction recorded : "+transactionType.get(i)+" of amount : "+transactionAmount.get(j));
        }   
    }


    //withraw money from account
    public void withdraw(RegisteredBank_Accounts user){
        double currentBalance = checkBalance(user);
        System.out.println("\nYour Current Balance is : "+currentBalance);
        System.out.print("\nPlease enter the amount you want to withdraw (in digits): ");
        double amount = input.nextDouble();
        boolean isSufficient = isSufficientBalance(user, amount);
        if(isSufficient){
            currentBalance -= amount;
            user.setCurrentBalance(currentBalance);
            System.out.println("\nYou have successfully withdrawn "+amount+" from your account.");
            System.out.println("Your current balance is : "+currentBalance);
            storeTransactionHistory(user, amount, "Withdrawal");
        }

    }

    public double checkBalance(RegisteredBank_Accounts user){
        double currentBalance = user.getCurrentBalance();
        return currentBalance;
    }


    public boolean isSufficientBalance(RegisteredBank_Accounts user, double amount){
        double currentBalance = checkBalance(user);
        if(currentBalance >= amount){
            return true;
        }
        else{
            System.out.println("\nInsufficient balance. Please try again. ");
            return false;
        }
    }

        public void deposit(RegisteredBank_Accounts user){
            System.out.print("\nPlease enter the amount you want to deposit (in digits) : ");
            double depositAmount = input.nextDouble();
            double currentBalance = user.getCurrentBalance();
            double updatedBalance = currentBalance + depositAmount;
            user.setCurrentBalance(updatedBalance);
            System.out.println("\nYou have successfully deposited "+depositAmount+" in your account. ");
            System.out.println("\nYour current balance is : "+updatedBalance);
            storeTransactionHistory(user, depositAmount, "Deposit");
        }

        public int transfer(RegisteredBank_Accounts user){
            int accountNumber, transferUserIndex;
            do{
            System.out.println("\nPlease enter the details of account in which you want to transfer. ");
            System.out.print("\nTransfer Account details, Enter account number (in digits) : ");
            accountNumber = input.nextInt();
            transferUserIndex = checkAccountExistence(user, accountNumber);
            if(transferUserIndex >= 0){
                System.out.println("\nTransfer Account found..!");
            }else{
                System.out.println("\nAccount not found. Please try again.");
                System.out.print("\nDo you want to Quit (yes or no) ? ");
                String response = input.next();
                if(response.equals("yes")){
                    System.out.println("\nThank you for using Bank of Andhra ATM services. Have a great day !\n");
                    return 0;
                }
            }
            }while(transferUserIndex < 0);

            System.out.print("\nNow please enter the amount you want to transfer (in digits) : ");
            double transferAmount = input.nextDouble();
            double currentBalance = checkBalance(user);
            boolean isSufficient = isSufficientBalance(user, transferAmount);
            if(isSufficient){
                currentBalance -= transferAmount;
                user.setCurrentBalance(currentBalance);
                double addTransferAccountBalance;
                addTransferAccountBalance = RegisteredBank_Accounts.users[transferUserIndex].getCurrentBalance() + transferAmount;
                RegisteredBank_Accounts.users[transferUserIndex].setCurrentBalance(addTransferAccountBalance);
                System.out.println("\nYou have successfully transferred "+transferAmount+" to the following account no : "+accountNumber);
                System.out.println("\nYour Current balance is : "+currentBalance);
                String type = (String)"transferred to account no "+accountNumber;
                storeTransactionHistory(user, transferAmount, type);
                type = (String)"Recieved from account no "+RegisteredBank_Accounts.users[transferUserIndex].getAccountNumber();
                storeTransactionHistory(RegisteredBank_Accounts.users[transferUserIndex], transferAmount, type);
            }
            return 1;

        }

        public int checkAccountExistence(RegisteredBank_Accounts user, int accountNumber){
            for(int i = 0; i < RegisteredBank_Accounts.activeCustomers; i++){
                if(accountNumber == user.getAccountNumber()){
                continue;
            }
                if(accountNumber == RegisteredBank_Accounts.users[i].getAccountNumber()){
                    return i;
                }
            }
            return -1;
        }



        public void storeTransactionHistory(RegisteredBank_Accounts user, double amount, String transactionType){
            user.transactionType.add(transactionType);
            user.transactionAmount.add(amount);
            int transactionsCount = user.getTransactionsCount();
            user.setTransactionsCount(++transactionsCount); 
        }
    }

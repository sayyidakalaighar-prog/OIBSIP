// Create a program

import java.util.Scanner;
class Customer_Account{
    // static variables
    

    final static int maxAttempts = 3;
    final  int maxBankAccounts = RegisteredBank_Accounts.activeCustomers;
    public static boolean isAuthenticated = false;
    static int attempt = 0;


    Customer_Account(int customerID, int accountPIN ){
            for(int i = 0; i < maxBankAccounts; i++){
            if(customerID == RegisteredBank_Accounts.users[i].getCustomerID() ){
                if(accountPIN == RegisteredBank_Accounts.users[i].getAccountPIN()){
                    System.out.println("\nCongrats !,Login Successful. \n"+RegisteredBank_Accounts.users[i].getCustomerName()+", Welcome to Bank of Andhra ATM services. ");
                    isAuthenticated = true;
                    AtmInterface show = new AtmInterface(i);
                    break;
                }
                else{
                    System.out.println("\nIncorrect PIN. Please try again. ");
                    attempt++; 
                    break;   
                }
            }
            if(i == maxBankAccounts - 1){
                attempt++;
                System.out.println("\nIncorrect User ID. Please try again. ");
            }
            }
            
        
        if(!isAuthenticated && attempt == maxAttempts){
            System.out.println("\nMaximum login attempts exceeded. Access denied. \n");
        }   
}
}
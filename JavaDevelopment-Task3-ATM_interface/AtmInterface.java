

import java.util.Scanner;
class AtmInterface{
    
   static Scanner input = new Scanner(System.in);
   Money_Transactions transaction = new Money_Transactions();

    static boolean userDoNotWantQuit = true;
    static int i;


    AtmInterface(int userIndex){
        i = userIndex;
        while(userDoNotWantQuit){

        System.out.println("\n  BANK OF ANDHRA ATM Main Menu :  ");
        System.out.println("1. Transaction History (press 1) ");
        System.out.println("2. WithDraw (press 2) ");
        System.out.println("3. Deposit (press 3) ");
        System.out.println("4. Transfer (press 4) ");
        System.out.println("5. Quit (press 5) ");


        System.out.print("\nPlease select an option from the above menu : ");
        int option = input.nextInt();
    
        switch(option){
            case 1 :
                transaction.transactionHistory(RegisteredBank_Accounts.users[userIndex]);
                break;
                case 2 :
                    transaction.withdraw(RegisteredBank_Accounts.users[userIndex]);
                    break;
                    case 3 :
                        transaction.deposit(RegisteredBank_Accounts.users[userIndex]);
                        break;
                        case 4 :
                            transaction.transfer(RegisteredBank_Accounts.users[userIndex]);
                            break;
                            case 5 :
                                System.out.println("\n"+RegisteredBank_Accounts.users[userIndex].getCustomerName()+", Thank you for using Bank Of Andhra ATM services.\nHave a great day ! \n");
                                userDoNotWantQuit = false;
                                break;
                                default :
                                    System.out.println("\nInvalid option selected. Please try again. ");
                                    break;
        }

        if(userDoNotWantQuit){
        System.out.print("\nAre you interested to do another bank transaction (yes or no) ? ");
        String response = input.next();

        if(!response.equalsIgnoreCase("yes")){
            System.out.println("\n"+RegisteredBank_Accounts.users[i].getCustomerName()+", Thank you for using Bank Of Andhra services. \nHave a great day !\n");
            userDoNotWantQuit = false;
        }
        }
    }
    }
}

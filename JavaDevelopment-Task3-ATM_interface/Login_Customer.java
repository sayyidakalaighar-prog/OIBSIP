
import java.util.Scanner;
import java.util.InputMismatchException;
class Login_Customer{
    Scanner input = new Scanner(System.in);

    public void start(){
        try{
        System.out.println("\nPlease enter your details to login. ");
        System.out.println("Enter your userID : ");
        int userID = input.nextInt();
        System.out.println("Enter your PIN : ");
        int userPIN = input.nextInt();

        Customer_Account customer = new Customer_Account(userID, userPIN);
    } catch(InputMismatchException e){
        System.out.println(e+"\nInvalid input. please enter valid details. ");
        input.nextLine();
    }
}
}
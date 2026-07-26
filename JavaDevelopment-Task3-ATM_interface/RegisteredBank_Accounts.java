import java.util.Scanner;
import java.util.ArrayList;

public class RegisteredBank_Accounts{
    Scanner input = new Scanner(System.in);
    // static variables
    
    static String bankName = "Bank of Andhra";
    static String bankIFSC = "BOA529";

     // properties
    private String customerName;
    private int accountNumber;
    private int customerID;
    private int accountPIN;
    private double currentBalance;
    private int transactionsCount;

    // Array list for transaction tracking
    ArrayList<String> transactionType = new ArrayList<String>();
    ArrayList<Double> transactionAmount = new ArrayList<Double>();
    


    // setters and getters -- NAME
    public void setCustomerName(String customerName){
        this.customerName = customerName;
    }

    public String getCustomerName(){
        return this.customerName;
    }

    // ACCOUNT NUMBER
    public void setAccountNumber(int accountNumber){
        this.accountNumber = accountNumber;
    }

    public int getAccountNumber(){
        return this.accountNumber;
    }

    // CUSTOMER ID
    public void setCustomerID(int customerID){
        this.customerID = customerID;
    } 

    public int getCustomerID(){
        return this.customerID;
    }

    // ACCOUNT PIN
    public void setAccountPIN(int accountPIN){
        this.accountPIN = accountPIN;
    }

    public int getAccountPIN(){
        return this.accountPIN;
    }
    
    // cuurent balance
    public void setCurrentBalance(double currentBalance){
        this.currentBalance = currentBalance;
    }

    public double getCurrentBalance(){
        return this.currentBalance;
    }
    
    public void setTransactionsCount(int transactionsCount){
        this.transactionsCount = transactionsCount;
    }

    public int getTransactionsCount(){
        return this.transactionsCount;
    }

    public void setTransactionType(String transactionType){
        this.transactionType.add(transactionType);
    }

    public ArrayList<String> getTransactionType(){
        return this.transactionType; 
    }

    public void setTransactionAmount(double transactionAmount){
        this.transactionAmount.add(transactionAmount);
    }

    public ArrayList<Double> getTransactionAmount(){
        return this.transactionAmount;
    }


    public static RegisteredBank_Accounts[] users = new RegisteredBank_Accounts[1000];
    public static int totalUsers = 0;

    static{
        users[0] = new RegisteredBank_Accounts();
        users[0].setCustomerName("Sayyida");
        users[0].setAccountNumber(529001);
        users[0].setCustomerID(100109);
        users[0].setAccountPIN(1234);
        users[0].setCurrentBalance(5000.00);
        users[0].setTransactionsCount(1);
        users[0].setTransactionType("Initial Deposit");
        users[0].setTransactionAmount(5000.00);
        totalUsers++;

        users[1] = new RegisteredBank_Accounts();
        users[1].setCustomerName("Afsheen");
        users[1].setAccountNumber(529002);
        users[1].setCustomerID(100110);
        users[1].setAccountPIN(1235);
        users[1].setCurrentBalance(5000.00);
        users[1].setTransactionsCount(1);
        users[1].setTransactionType("Initial Deposit");
        users[1].setTransactionAmount(5000.00);
        totalUsers++;

        users[2] = new RegisteredBank_Accounts();
        users[2].setCustomerName("Navya Deepthi");
        users[2].setAccountNumber(529003);
        users[2].setCustomerID(100111);
        users[2].setAccountPIN(1111);
        users[2].setCurrentBalance(5000.00);
        users[2].setTransactionsCount(1);
        users[2].setTransactionType("Initial Deposit");
        users[2].setTransactionAmount(5000.00);
        totalUsers++;

        users[3] = new RegisteredBank_Accounts();
        users[3].setCustomerName("Raju");
        users[3].setAccountNumber(529004);
        users[3].setCustomerID(100112);
        users[3].setAccountPIN(2222);
        users[3].setCurrentBalance(5000.00);
        users[3].setTransactionsCount(1);
        users[3].setTransactionType("Initial Deposit");
        users[3].setTransactionAmount(5000.00);
        totalUsers++;

        users[4] = new RegisteredBank_Accounts();
        users[4].setCustomerName("Radha");
        users[4].setAccountNumber(529005);
        users[4].setCustomerID(100113);
        users[4].setAccountPIN(3333);
        users[4].setCurrentBalance(5000.00);
        users[4].setTransactionsCount(1);
        users[4].setTransactionType("Initial Deposit");
        users[4].setTransactionAmount(5000.00);
        totalUsers++;

        users[5] = new RegisteredBank_Accounts();
        users[5].setCustomerName("Kiran Kumar");
        users[5].setAccountNumber(529006);
        users[5].setCustomerID(100114);
        users[5].setAccountPIN(4444);
        users[5].setCurrentBalance(5000.00);
        users[5].setTransactionsCount(1);
        users[5].setTransactionType("Initial Deposit");
        users[5].setTransactionAmount(5000.00);
        totalUsers++;

        users[6] = new RegisteredBank_Accounts();
        users[6].setCustomerName("Michael George");
        users[6].setAccountNumber(529007);
        users[6].setCustomerID(100115);
        users[6].setAccountPIN(5555);
        users[6].setCurrentBalance(5000.00);
        users[6].setTransactionsCount(1);
        users[6].setTransactionType("Initial Deposit");
        users[6].setTransactionAmount(5000.00);
        totalUsers++;

        users[7] = new RegisteredBank_Accounts();
        users[7].setCustomerName("Salman Khan");
        users[7].setAccountNumber(529008);
        users[7].setCustomerID(100116);
        users[7].setAccountPIN(6666);
        users[7].setCurrentBalance(5000.00);
        users[7].setTransactionsCount(1);
        users[7].setTransactionType("Initial Deposit");
        users[7].setTransactionAmount(5000.00);
        totalUsers++;

        users[8] = new RegisteredBank_Accounts();
        users[8].setCustomerName("Ambedkar");
        users[8].setAccountNumber(529009);
        users[8].setCustomerID(100117);
        users[8].setAccountPIN(7777);
        users[8].setCurrentBalance(5000.00);
        users[8].setTransactionsCount(1);
        users[8].setTransactionType("Initial Deposit");
        users[8].setTransactionAmount(5000.00);
        totalUsers++;

        users[9] = new RegisteredBank_Accounts();
        users[9].setCustomerName("John Doe");
        users[9].setAccountNumber(529010);
        users[9].setCustomerID(100118);
        users[9].setAccountPIN(8888);
        users[9].setCurrentBalance(5000.00);
        users[9].setTransactionsCount(1);
        users[9].setTransactionType("Initial Deposit");
        users[9].setTransactionAmount(5000.00);
        totalUsers++;

        users[10] = new RegisteredBank_Accounts();
        users[10].setCustomerName("Taj ");
        users[10].setAccountNumber(529011);
        users[10].setCustomerID(100119);
        users[10].setAccountPIN(9999);
        users[10].setCurrentBalance(5000.00);
        users[10].setTransactionsCount(1);
        users[10].setTransactionType("Initial Deposit");
        users[10].setTransactionAmount(5000.00);
        totalUsers++;
    }
     
    public static int activeCustomers = totalUsers;
       public static void main(String[] args){
        
    }
}


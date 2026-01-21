import java.util.*;
class Customer{
    private String UserName;
    private int AccNum;
    private double balance;
    Customer(String name, int acc, double bal){
        this.UserName = name;
        this.AccNum = acc;
        this.balance = bal;
    }
    public void deposit(double amt){
        if(amt>0){
            balance += amt;
            System.out.println("Deposited Amount:"+amt);
        }
    }
    public void withdraw(double amt){
        if(amt>0 && amt<=balance){
            balance -= amt;
            System.out.println("Withdrawn Amount:"+amt);
        }
    }
    public double getBalance(){
        return balance;
    }
    public void AccDetails(){
        System.out.println("Customer Name: "+UserName);
        System.out.println("Account Number: "+AccNum);
        System.out.println("User Balance: "+balance);
    }
}
public class BankSystem {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Enter your Account Num: ");
        int acc = sc.nextInt();
        System.out.println("Enter Account Balance: ");
        double bal = sc.nextDouble();

        BankAccount account = new BankAccount(name, acc, bal);
        int choice;


    }
    
}

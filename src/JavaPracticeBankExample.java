// package basics;
import java.util.*;


class BankAccount {
    // int balance; // Instance variable (har object ka apna dabba)

    // Instance method (bina static ke)
    void checkBalance(int balance) {
        System.out.println("Balance hai rajat ka: " + balance);
    }
    void checkBalance2(int balance) {
        System.out.println("Balance hai rahul ka: " + balance);
    }

    // Static method
}

public class JavaPracticeBankExample {

    static void bankRules(/*int a , */int b) {
        if(/*a<=1000 && */b<=1000)
        {

            System.out.println("Minimum balance 1000 hona chahiye.");
        }
        else
            System.out.println("success");
        // System.out.println(balance);  <-- YAHAN ERROR AAYEGA!
    }
    public static void main (String[] args)
    {
        // BankAccount rahul = new BankAccount();
        BankAccount rajat = new BankAccount();
        Scanner obj = new Scanner(System.in);

        // System.out.println("Enter balance of rahul: ");
        // int balanceInput = obj.nextInt();

        System.out.println("Enter balance of rajat: ");

        int balanceInput2 = obj.nextInt();


        // rahul.balance = balanceInput;
        // rajat.balance = balanceInput2;

        // rahul.checkBalance();
        // rajat.checkBalance();

        bankRules(balanceInput2);
    }

}


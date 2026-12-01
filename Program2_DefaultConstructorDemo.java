class BankAccount{
String accountNumber;
String accountHolder;
double balance;
BankAccount(){
accountNumber="1234";
accountHolder="Aditi";
balance=56000.00;
}
void displayAccountInfo(){
System.out.println("Account Details");
System.out.println("Name: "+ accountHolder);
System.out.println("Äccount Number: "+ accountNumber);
System.out.println("Account Balance: "+ balance);
}
}
public class Program2_DefaultConstructorDemo{
public static void main(String[]args){
BankAccount b1=new BankAccount();
b1.displayAccountInfo();
}
}

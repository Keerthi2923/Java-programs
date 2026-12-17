class BankAccountManagementSystem{
static double interestRate=6.0;
int accountNumber;
double balance;
BankAccountManagementSystem(int accountNumber,double balance){
this.accountNumber=accountNumber;
this.balance=balance;
}
static void changeInterestRate(double rate){
interestRate=rate;
}
static double calculateInterest(double balance){
return balance*interestRate/100;
}
void display(){
System.out.println("Account Number: "+accountNumber);
System.out.println("Balance: "+balance);
System.out.println("Interest: "+calculateInterest(balance));
}
public static void main(String[] args){
BankAccountManagementSystem a1=new BankAccountManagementSystem(1001,50000);
BankAccountManagementSystem a2=new BankAccountManagementSystem(1002,75000);
System.out.println("Initial Interest Rate: "+interestRate+"%");
a1.display();
a2.display();
changeInterestRate(8.0);
System.out.println("Revised Interest Rate: "+interestRate+"%");
a1.display();
a2.display();
}
}
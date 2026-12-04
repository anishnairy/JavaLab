package transaction;
public class Accounts
{
   int accno;
   double balance;
   
   public Accounts(int a, double b)
   {
      accno=a;
      balance=b;
   }
   
   public void deposit(double amt)
   {
      balance+=amt;
      System.out.println(amt+" deposited");
   }
   public void withdraw(double amt)
   {
      balance-=amt;
      System.out.println(amt+" withdrawn");
   }
   
   public int getaccno()
   {
      return accno;
   }

   public double getbalance()
   {
      return balance;
   }
}
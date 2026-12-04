import transaction.Accounts;
import reports.TransactionReport;

class Main
{
   public static void main(String args[])
   {
      Accounts ac1= new Accounts(1001, 560012.38);
      TransactionReport r= new TransactionReport();
      
      System.out.println("Initial Details: ");
      r.treport(ac1);
      
      ac1.deposit(2500.12);
      r.treport(ac1);
      
      ac1.withdraw(1000);
      r.treport(ac1);
   }
}
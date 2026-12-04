package reports;
import transaction.Accounts;

public class TransactionReport
{
   public void treport(Accounts ac)
   {
      System.out.println("\n--Transaction Report--");
      System.out.println("Account number: "+ac.getaccno());
      System.out.println("Balance: "+ac.getbalance());
      System.out.println("--End of Report--\n");
   }
}
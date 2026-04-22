import java.util.LinkedHashMap;
public class Login
{
    public void checkBalance(LinkedHashMap<Integer,Creation_Account> account,int phoneNumber)
    {
        if((account.get(phoneNumber)).getBalance() ==0) 
        {
            System.out.println("your balance is zero");
        }
        else{
            System.out.println("your balance is "+ (account.get(phoneNumber)).getBalance());
        }

    }
    public Void depositeMoney(LinkedHashMap<Integer,Creation_Account> account,int phoneNumber,double amount)
    {
        double balance=(account.get(phoneNumber)).getBalance();
        balance=balance+amount;
        (account.get(phoneNumber)).setBalance(balance);
        System.out.println("deposite successful");

       return null; 
    }
    public void TransferMoney(LinkedHashMap<Integer,Creation_Account> account,int senderPhoneNumber,int receiverPhoneNumber,double amount)
    {
            double bank_balance=(account.get(senderPhoneNumber)).getBalance();
            if(amount>bank_balance)
            {
                System.out.println("Insufficent balance");

            }
            else{
                account.get(senderPhoneNumber).setBalance(amount-bank_balance);
                double reciveramount=account.get(receiverPhoneNumber).getBalance();
                account.get(receiverPhoneNumber).setBalance(amount+reciveramount);
                System.out.println("The amount trancation succesfully");


                
            }
    }
}
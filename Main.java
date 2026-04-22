

import java.lang.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       LinkedHashMap<Integer,Creation_Account> accounts=new LinkedHashMap<>();

        System.out.println("welcome to the bank");
        while (true)
        {
            System.out.println("1 -> creation account");
            System.out.println(" ");
            System.out.println("2 -> login account");
             System.out.println(" ");
            
            System.out.println("3-> details of the lone");
             System.out.println(" ");
            System.out.println("about this bank");
             System.out.println(" ");
            System.out.println("entre :");
             System.out.println(" ");
            int choice=sc.nextInt();
            switch(choice)
            {
                  case 1:
                      System.out.println("entre your name");
                      sc.nextLine();
                      String name=sc.nextLine();
                      System.out.println("entre your email");
                      
                      String email=sc.nextLine();
                      System.out.println("entre your age");
                      
                      int age=sc.nextInt();
                      sc.nextLine();

                      System.out.println("entre your gender");
                    
                      String gender=sc.nextLine();

                        System.out.println("entre your phone number");
                       
                        int phone=sc.nextInt();
                        
                        System.out.println("entre your balance");
                       
                        double balance=sc.nextDouble();
                        Creation_Account account=new Creation_Account(age,name,email,gender,phone,balance);
                        accounts.put(phone,account);
                        System.out.println("account created successfully");
                        break;
                    case 2:
                        System.out.println("entre your phone number");
                        sc.nextLine();
                        int phoneNumber=sc.nextInt();
                        if(accounts.containsKey(phoneNumber))
                        {
                            System.out.println("login successful");
                            System.out.println("welcome "+  (accounts.get(phoneNumber)).getName());
                            System.out.println("1->check bank balance");
                            System.out.println("2->deposite money");
                        System.out.println("3->tranferamount");
                        System.out.println("entry: ");
                        sc.nextLine();
                        int n=sc.nextInt();
                        Login login=new Login();
                        switch(n)
                        {
                            case 1: 
                            System.out.println("entry phone number: ");
                            sc.nextLine();
                            int p_n=sc.nextInt();
                            login.checkBalance(accounts, p_n);
                            break;
                            case 2:
                                System.out.println("Entry the amount:");
                                sc.nextLine();
                                double money=sc.nextDouble();
                                System.out.println("entry the phone number:");
                                sc.nextLine();
                                int p_e=sc.nextInt();
                                login.depositeMoney(accounts, p_e, money);
                                break;
                            case 3:
                                System.out.println("Entry the phone number of reciver") ;
                                sc.nextLine();
                                int reciverPhoneNumber=sc.nextInt();
                                System.out.println("Entry the amount:");
                                sc.nextLine();
                                int mon=sc.nextInt();
                                login.TransferMoney(accounts, phoneNumber, reciverPhoneNumber, mon);


                        }

                        }
                        else{
                            System.out.println("in vailde :");
                        }
                        break;
                case 3:
                    System.out.println("this bank is the best bank in the world \n it provide the best services in the world it can offer the life along service and the fixed depoist \n and it provide the 300 % intersect rate no in the world can't produices the this much ammount \n it located in the chennai in the tamilnadiu contect \n number :9989325330 in the world iam waiting to see you ");
                    break ;
                            

            }
        }


    }
}

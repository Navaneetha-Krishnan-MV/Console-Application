package AtmService;

import java.util.Scanner;

public class AtmAdminLoop {
    public static void beginLoop(){

        Scanner s  =new Scanner(System.in);
        while (true){

            System.out.println("1. Deposit Money");
            System.out.println("2. Balance Checker");
            System.out.println("3. Exit");
//            System.out.println("3. No of Transactions Today");

            int choice = Integer.parseInt(s.nextLine());

            switch (choice){
                case 1:
                    // ATM Deposit
                    System.out.println("Enter the denominations to be deposited : ");
                    System.out.println("Enter no of 500's : ");
                    int c_500 = Integer.parseInt(s.nextLine());
                    System.out.println("Enter no of 200's : ");
                    int c_200 = Integer.parseInt(s.nextLine());
                    System.out.println("Enter no of 100's : ");
                    int c_100 = Integer.parseInt(s.nextLine());
                    AtmMachine.setCount_500(c_500);
                    AtmMachine.setCount_200(c_200);
                    AtmMachine.setCount_100(c_100);
                    int deposit = c_500*500 + c_200*200 + c_100*100;
                    AtmMachine.setBalance(AtmMachine.getBalance() + deposit);
                    System.out.println("Amount deposited into the ATM Successfully");
                    System.out.println("Total Balance : "+ AtmMachine.getBalance());
                    break;
                case 2:
                    //Balance Checker
                    System.out.println("No of 500's : " + AtmMachine.getCount_500());
                    System.out.println("No of 200's : "+ AtmMachine.getCount_200());
                    System.out.println("No of 100's : "+ AtmMachine.getCount_100());
                    System.out.println("Total Amount : "+AtmMachine.getBalance());
                    break;
                case 3:
                    System.out.println("Exiting ADMIN operations !");
                    return;
                default:
                    break;
            }
        }
    }
}

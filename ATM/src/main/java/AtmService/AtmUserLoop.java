package AtmService;

import UserService.User;

import java.util.Scanner;

public class AtmUserLoop {

    private User currentUser;

    public AtmUserLoop(User currentUser){
        this.currentUser = currentUser;
    }

    public AtmUserLoop(){

    }

    public void beginLoop() throws Exception{

        Scanner s = new Scanner(System.in);

        int amount = 0;
        while(true){

            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Balance Check");
            System.out.println("4. Transaction");
            System.out.println("5. Exit");

            int choice = Integer.parseInt(s.nextLine());

            switch (choice){

                case 1:
                    System.out.println("Enter the amount to be withdraw : ");
                    amount = Integer.parseInt(s.nextLine());
                    int curBalance = this.currentUser.getBalance();
                    if(!AtmMachine.isDenominationValid(amount)){
                        System.out.println("Entered denomination is not valid. Enter proper ones ! ");
                        break;
                    }
                    if(curBalance < amount){
                        System.out.println("You didn't have enough balance !");
                        break;
                    }
                    if(!AtmMachine.withdrawAmount(amount)){
                        System.out.println("No sufficient balance in ATM");
                        break;
                    }
                    this.currentUser.setBalance(curBalance - amount);
                    System.out.println("Amount withdrawn Successfully");
                    System.out.println("Total Balance is "+this.currentUser.getBalance());
                    break;
                case 2:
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
                    this.currentUser.credit(deposit);
                    System.out.println("Amount deposited into the Account Successfully");
                    System.out.println("Total Balance is "+this.currentUser.getBalance());
                    break;
                case 3:
                    System.out.println("Balance is "+this.currentUser.getBalance());
                    break;
                case 4:
                    //transaction
                    System.out.println("Enter the Account id (Receivers) : ");
                    String receiverId = s.nextLine();
                    System.out.println("Enter the Amount to be sent ! ");
                    amount = Integer.parseInt(s.nextLine());

                    if(this.currentUser.getBalance() < amount){
                        throw new Exception("Entered Amount is less than Balance");
                    }
                    User receiver = User.getUserById(receiverId);

                    if(receiver == null){
                        throw new Exception("User with the provided Account id doesn't Exist");
                    }
                    try {
                        this.currentUser.debit(amount);
                        receiver.credit(amount);
                        System.out.println("Transaction Done Successfully");
                    }catch (Exception e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 5:
                    System.out.println("Exiting ATM operations ! ");
                    return;
                default:
                    System.out.println("Enter valid Operation");
                    break;
            }
        }
    }
}

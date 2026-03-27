package UserService;

import AtmService.AtmUserLoop;

import java.util.Scanner;

public class UserLoop {

    public static User currentUser;

    public static void beginLoop()  {

        String account_id;
        User cur;
        int pin;

        while (true) {
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. ATM");
            System.out.println("4. Exit");

            Scanner s = new Scanner(System.in);

            int choice = Integer.parseInt(s.nextLine());

            switch (choice) {
                case 1: // For Registration
                    System.out.println("Enter User Name : ");
                    String name = s.nextLine();
                    System.out.println("Enter Account Id : ");
                    account_id = s.nextLine();
                    cur = User.isUserExist(account_id);
                    if (cur != null) {
                        System.out.println("User already Exists Try Login");
                        break;
                    }
                    System.out.println("Enter your pin : ");
                    pin = s.nextInt();
                    System.out.println("Enter initial amount : ");
                    int amount = s.nextInt();
                    s.nextLine();
                    currentUser = User.register(name , account_id , pin , amount);
                    System.out.println("UserService " +name+" Registered Successfully !");
                    break;
                case 2: // For Login
                    System.out.println("Enter Account Id : ");
                    account_id = s.nextLine();
                    cur = User.isUserExist(account_id);
                    if (cur == null) {
                        System.out.println("User doesnt exist Try Register");
                        break;
                    }
                    System.out.println("Enter Pin : ");
                    pin = s.nextInt();
                    s.nextLine();
                    currentUser = User.login(account_id , pin);
                    System.out.println("User Login Successfully !");
                    break;
                case 3:
                    if(currentUser == null){
                        System.out.println("Register / Login First !");
                        break;
                    }
                    try {
                        AtmUserLoop aloop = new AtmUserLoop(currentUser);
                        aloop.beginLoop();
                    }catch (Exception e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 4:
                    System.out.println("Exiting and Logging out user");
                    currentUser = null;
                    return;
            }

        }
    }
}

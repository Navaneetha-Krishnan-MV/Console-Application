import AtmService.AtmAdminLoop;
import UserService.UserLoop;

import java.util.Scanner;

public class Main {

    public static void  main(String[] args){

        Scanner s = new Scanner(System.in);

        System.out.println("Welcome !! ");


        while(true) {
                System.out.println("1. Admin");
                System.out.println("2. User");
                System.out.println("3. Exit");

                int choice = Integer.parseInt(s.nextLine());

                switch (choice) {

                    case 1:
                        System.out.println("Enter ADMIN User Id : ");
                        String adminId = s.nextLine();
                        System.out.println("Enter ADMIN Password");
                        String adminPassword = s.nextLine();

                        if(adminId.equals("admin") && adminPassword.equals("admin")){
                            AtmAdminLoop.beginLoop();
                        }else{
                            System.out.println("Admin Credentials are wrong ! ");
                        }
                        break;
                    case 2:
                        UserLoop.beginLoop();
                        break;
                    case 3:
                        System.out.println("Exiting the application");
                        return;
                    default:
                        return;
                }
        }
    }
}

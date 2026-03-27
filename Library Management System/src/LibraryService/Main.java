package LibraryService;


import AdminService.Admin;
import AdminService.AdminLoop;
import BorrowerService.Borrower;
import BorrowerService.BorrowerLoop;

import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Scanner s = new Scanner(System.in);
        AdminLoop aloop;
        BorrowerLoop bloop;

        String emailId;
        String password;
        while(true){

            System.out.println("Welcome to Library Management System !!");
            System.out.println("Select your role : ");
            System.out.println("   1.Admin");
            System.out.println("   2.User");
            System.out.println("3.Exit");

            int choice = Integer.parseInt(s.nextLine());

            switch (choice){

                case 1:
                    System.out.println("Enter you Email ID : ");
                    emailId = s.nextLine();
                    System.out.println("Enter your Password : ");
                    password = s.nextLine();

                    try {
                        Admin admin = Library.getInstance().verifyAdmin(emailId , password);
                        aloop = new AdminLoop(admin);
                        aloop.beginLoop();
                    }catch (Exception e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 2:
                    System.out.println("Enter you Email ID : ");
                    emailId = s.nextLine();
                    System.out.println("Enter your Password : ");
                    password = s.nextLine();

                    try {
                        Borrower borrower = Library.getInstance().verifyBorrower(emailId , password);
                        bloop = new BorrowerLoop(borrower);
                        bloop.beginLoop();
                    }catch (Exception e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    System.out.println("Exiting Application !");
                    return;
                default:
                    return;

            }
        }
    }

}

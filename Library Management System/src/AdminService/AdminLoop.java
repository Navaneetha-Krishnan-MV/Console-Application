package AdminService;

import BorrowerService.Borrower;
import LibraryService.Library;

import java.util.Scanner;

public class AdminLoop {

    private Admin curAdmin;

    public AdminLoop(Admin admin){
        this.curAdmin = admin;
    }

    public AdminLoop(){
    }

    public void beginLoop(){
        Scanner sc = new Scanner(System.in);
        String name;
        String emailAddress;
        String password;
        while (true){

            System.out.println("1. Add admin");
            System.out.println("2, Add Borrower");
            System.out.println("3. Remove Borrower");
            System.out.println("4. Add Book");
            System.out.println("5. Remove Book");
            System.out.println("6. Exit");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice){

                case 1:
                    System.out.println("Enter admin name : ");
                    name = sc.nextLine();
                    System.out.println("Enter admin email address");
                    emailAddress = sc.nextLine();
                    System.out.println("Enter password (default emailId) ");
                    password = sc.nextLine();

                    if(password.isEmpty()){
                        password = emailAddress;
                    }
                    curAdmin.addAdmin(name , emailAddress , password);
                    break;
                case 2:
                    System.out.println("Enter borrower Name : ");
                    name = sc.nextLine();
                    System.out.println("Enter borrower Email Address : ");
                    emailAddress = sc.nextLine();
                    System.out.println("Enter password (default emailId) : ");
                    password = sc.nextLine();

                    if(password.isEmpty()){
                        password = emailAddress;
                    }
                    curAdmin.addBorrower(name , emailAddress , password);
                    break;
                case 3:
                    System.out.println("Enter email address of Borrower : ");
                    emailAddress = sc.nextLine();
                    curAdmin.removeBorrower(emailAddress);
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    return;
            }
        }
    }
}

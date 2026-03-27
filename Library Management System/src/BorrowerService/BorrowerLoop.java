package BorrowerService;

import LibraryService.Library;
import Type.SEARCH_TYPE;

import java.util.Scanner;

public class BorrowerLoop {

    private Borrower curBorrower;
    private Library  libDao;
    private static final String ISBN_FORMAT_REGEX = "^[0-9X-]+$";

    public  BorrowerLoop(Borrower borrower){
        libDao = Library.getInstance();
        this.curBorrower = borrower;
    }

    public  BorrowerLoop(){

    }

    public void beginLoop(){
        String val;
        Scanner sc = new Scanner(System.in);

        while (true){

            System.out.println("1. ListBooks");
            System.out.println("2. Add to Cart");
            System.out.println("3. Remove from Cart");
            System.out.println("4. Exit");

            int choice = Integer.parseInt(sc.nextLine());
            switch (choice){

                case 1:
                    curBorrower.listBooks();
                    break;
                case 2:
                    System.out.println("Enter Name/ISBN of book to add : ");
                    val = sc.nextLine();

                    try{
                        if(val.matches(ISBN_FORMAT_REGEX)) {
                            curBorrower.addToCart(val, SEARCH_TYPE.ISBN);
                        }else{
                            curBorrower.addToCart(val, SEARCH_TYPE.Name);
                        }
                    }catch (Exception e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    System.out.println("Enter Name/ISBN of book to remove : ");
                    val = sc.nextLine();

                    try{
                        if(val.matches(ISBN_FORMAT_REGEX)) {
                            curBorrower.removeFromCart(val, SEARCH_TYPE.ISBN);
                        }else{
                            curBorrower.removeFromCart(val, SEARCH_TYPE.Name);
                        }
                    }catch (Exception e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 4:
                    return;
            }
        }
    }
}

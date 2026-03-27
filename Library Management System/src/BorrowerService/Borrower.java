package BorrowerService;

import java.util.*;
import java.time.LocalDate;
import BookStructure.Book;
import BookStructure.SingleBook;
import LibraryService.Library;
import LibraryService.User;
import Type.SEARCH_TYPE;

public class Borrower extends User {

    private Library libDao;
    private double securityDeposit;
    private boolean isHavingMemberShipCard;
    private double fine;
    private List<Book> cart;
    private Set<Book> previousBooks;
    private List<SingleBook> borrowedBooks;

    public  Borrower(String name , String emailAddress , String password){
        super(name, emailAddress, password);
        cart = new ArrayList<>();
        previousBooks = new HashSet<>();
        borrowedBooks = new ArrayList<>();
    }

    public void listBooks(){
        if(this.libDao == null) this.libDao = Library.getInstance();

        List<Book> books = this.libDao.getBooks();

        if(books.isEmpty()){
            System.out.println("No books are available");
            return;
        }

        for(int i=0;i<books.size();i++){
            Book cur = books.get(i);
            System.out.println(i+1+". "+cur);
        }
    }

    public  boolean isHolding(Book book){
        for(SingleBook iter : this.borrowedBooks){
            if(iter.getISBN().equals(book.getISBN())) return true;
        }
        return false;
    }

    public void addToCart(String val , SEARCH_TYPE type) throws Exception{
        if(this.libDao == null) this.libDao = Library.getInstance();

        List<Book> books = this.libDao.getBooks();
        int size = this.cart.size();

        if(type == SEARCH_TYPE.ISBN){
            for(Book iter : books){
                if(iter.getISBN().equals(val)){
                    if(size >= 3){
                        throw new Exception("At max only 3 book can be in Cart");
                    }else if(cart.contains(iter)){
                        throw new IllegalArgumentException("The book is already in the cart");
                    }else{
                        cart.add(iter);
                        System.out.println("Book with ISBN "+val+" has been added to the cart");
                        return;
                    }
                }
            }
            System.out.println("Book with the given ISBN is not found");
        }else{
            for(Book iter : books){
                if(iter.getName().equals(val)){
                    if(size >= 3){
                        throw new Exception("At max only 3 book can be in Cart");
                    }else if(cart.contains(iter)){
                        throw new IllegalArgumentException("The book is already in the cart");
                    }else{
                        cart.add(iter);
                        System.out.println("Book with Name "+val+" has been added to the cart");
                        return;
                    }
                }
            }
            System.out.println("Book with the given ISBN is not found");
        }
    }

    public void removeFromCart(String val , SEARCH_TYPE type) throws Exception{
        int size = this.cart.size();

        if(size == 0) throw new Exception("Cart is Empty");

        if(type == SEARCH_TYPE.ISBN){

            for(Book iter : this.cart){
                if(iter.getISBN().equals(val)){
                    this.cart.remove(iter);
                    System.out.println("Book with ISBN "+val+" removed from Cart !");
                    return;
                }
            }
            throw  new Exception("Book with the enter ISBN doesnt exist in the cart !");
        }else{
            for(Book iter : this.cart){
                if(iter.getName().equals(val)){
                    this.cart.remove(iter);
                    System.out.println("Book with name "+val+" removed from Cart !");
                    return;
                }
            }
            throw  new Exception("Book with the enter ISBN doesnt exist in the cart !");
        }
    }
    
    

}

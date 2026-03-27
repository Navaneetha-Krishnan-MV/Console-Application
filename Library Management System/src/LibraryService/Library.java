package LibraryService;

import AdminService.Admin;
import BookStructure.Book;
import BorrowerService.Borrower;

import java.util.ArrayList;
import java.util.List;

public class Library {

    private static Library instance;
    private List<Book> books;
    private List<Admin> admins;
    private List<Borrower> borrowers;

    private Library(){
        books = new ArrayList<>();
        admins = new ArrayList<>();
        borrowers = new ArrayList<>();

        this.admins.add(new Admin("admin","admin@gmail.com","admin"));
    }

    public static Library getInstance(){
        if(instance == null){
            instance = new Library();
        }
        return instance;
    }

    public Admin verifyAdmin(String emailAddress , String password) throws Exception{
        for(Admin admin : this.admins){
            if(admin.getEmailAddress().equals(emailAddress) && admin.getPassword().equals(password)){
                return admin;
            }
        }
        throw new Exception("Admin with Entered credentials doesnt exist");
    }

    public Borrower verifyBorrower(String emailAddress, String password) throws Exception{
        for(Borrower borrower : this.borrowers){
            if(borrower.getEmailAddress().equals(emailAddress) && borrower.getPassword().equals(password)){
                return borrower;
            }
        }
        throw new Exception("Borrower with Entered credentials doesnt exist");
    }

    public List<Book> getBooks() {
         return this.books;
    }

    public List<Admin> getAdmins(){
        return this.admins;
    }

    public List<Borrower> getBorrowers(){
        return this.borrowers;
    }

    public void addBook(Book book) throws IllegalArgumentException{
        if(this.books.contains(book)){
            throw new IllegalArgumentException("Book already exists !");
        }
        this.books.add(book);
    }

    public void removeBook(Book book) throws Exception{
        for(Borrower borrower : this.borrowers){
            if(borrower.isHolding(book)){
                throw new Exception("Borrowers having this book couldn't remove !");
            }
        }
        this.books.remove(book);
        System.out.println("Book is removed !");
    }

    public void addAdmin(Admin admin) throws IllegalArgumentException{
        if(this.admins.contains(admin)){
            throw new IllegalArgumentException("Admin already exists !");
        }
        this.admins.add(admin);
    }

    public void addBorrower(Borrower borrower) throws IllegalArgumentException{
        if(this.borrowers.contains(borrower)){
            throw new IllegalArgumentException("Borrower already Exists !");
        }
        this.borrowers.add(borrower);
    }

    public void removeBorrower(Borrower borrower) throws IllegalArgumentException{
        this.borrowers.remove(borrower);
    }
}

package BookStructure;

import BorrowerService.Borrower;

import java.util.List;

public class Book {

    private String name;
    private String ISBN;
    private int quantity;
    private double cost;
    private int noOfBorrows;
    private List<SingleBook> borrowers;

    @Override
    public String toString(){
       return "Name : "+this.name+" ISBN : "+this.ISBN+" Quantity : "+this.quantity+" Price : "+this.cost;
    }

    public String getISBN() {
        return this.ISBN;
    }
    public String getName(){
        return this.name;
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof Book)) return false;
        Book book = (Book) o;
        return this.ISBN.equals(book.getISBN());
    }
}

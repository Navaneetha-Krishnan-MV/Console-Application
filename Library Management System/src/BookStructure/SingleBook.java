package BookStructure;

import java.time.LocalDate;

public class SingleBook{

    private String ISBN;
    private LocalDate buyDate;
    private String ownedBy;
    private int extensionCount;

    SingleBook(String ISBN, LocalDate buyDate, int cost, String ownedBy, int extensionCount ){
        this.ISBN = ISBN;
        this.buyDate = buyDate;
        this.ownedBy = ownedBy;
        this.extensionCount = extensionCount;
    }

    public String getISBN(){
        return this.ISBN;
    }
}

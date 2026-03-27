package LibraryService;

public class User {

    private String name;
    private String emailAddress;
    private String password;

    public User(){

    }
    public User(String name , String emailAddress , String password){
        this.name = name;
        this.emailAddress = emailAddress;
        this.password = password;
    }

    public String getName(){
        return this.name;
    }
    public String getEmailAddress(){
        return this.emailAddress;
    }
    public String getPassword(){
        return this.password;
    }
}

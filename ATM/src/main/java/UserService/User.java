package UserService;

import java.util.HashMap;
import java.util.Map;

public class User {

    private String name;
    private String account_id;
    private int pin;
    private int balance;

    private static final Map<String , User> users = new HashMap<>();

    User(String name , String account_id , int pin , int balance){
        this.name = name;
        this.account_id = account_id;
        this.pin = pin;
        this.balance = balance;
    }

    User(){
    }

    public static User isUserExist(String account_id){
        return users.getOrDefault(account_id,null);
    }

    public static void printUsers(){

        if(users.isEmpty()) System.out.println("No users exist");

        for(String accId : users.keySet()){
            System.out.println(users.get(accId));
        }
    }

    public static User register(String name , String account_id , int pin , int balance){
        User cur = new User(name , account_id , pin , balance);
        users.put(cur.account_id , cur);
        //printUsers();
        return cur;
    }

    public void debit(int amount) throws Exception{
        if(this.balance < amount){
            throw new Exception("Not enough balance");
        }
        this.balance -= amount;
    }

    public void credit(int amount) throws Exception{
        this.balance += amount;
    }

    public static User login(String account_id , int pin){
        //printUsers();
        User cur = isUserExist(account_id);
        if(cur.getPin() == pin) return cur;
        return null;
    }

    public static User getUserById(String account_id){
        if(users.containsKey(account_id)) return users.get(account_id);
        return null;
    }
    public String getName(){
        return this.name;
    }

    public String getAccount_id(){
        return this.account_id;
    }

    public int getPin(){
        return this.pin;
    }

    public int getBalance(){
        return this.balance;
    }

    @Override
    public String toString(){
        return  "User Name : "+this.name+
                "User Account Id : "+this.account_id+
                "Pin : "+this.pin+
                "Balance : "+this.balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }
}

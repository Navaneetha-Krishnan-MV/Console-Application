package AtmService;

public class AtmMachine {

    private static int balance;
    private static int count_500;
    private static int count_200;
    private static int count_100;

    public static boolean isDenominationValid(int amount){
        return amount % 100 ==  0;
    }

    public static boolean withdrawAmount(int amount){

        int originalAmount = amount;
        int quotient = 0;
        int temp_500 = count_500;
        int temp_200 = count_200;
        int temp_100 = count_100;

        if(amount >= 500){
            quotient = amount/500;
            if(temp_500 >= quotient){
                temp_500 -= quotient;
            }else{
                quotient = temp_500;
                temp_500 = 0;
            }
            amount -= 500*quotient;
        }
        if(amount >= 200){
            quotient = amount/200;
            if(temp_200 >= quotient){
                temp_200 -= quotient;
            }else{
                quotient = temp_200;
                temp_200 = 0;
            }
            amount -= 200*quotient;
        }
        if(amount >= 100){
            quotient = amount/100;
            if(temp_100 >= quotient){
                temp_100 -= quotient;
            }else{
                quotient = temp_100;
                temp_100 = 0;
            }
            amount -= 100*quotient;
        }

        if(amount != 0) return false;
        count_500 = temp_500;
        count_200 = temp_200;
        count_100 = temp_100;
        balance -= originalAmount;
        return true;
    }

    public static int getBalance() {
        return balance;
    }

    public static void setBalance(int balance) {
        AtmMachine.balance = balance;
    }

    public static void setCount_500(int count){
        count_500 += count;
    }
    public static void setCount_200(int count){
        count_200 += count;
    }
    public static void setCount_100(int count){
        count_100 += count;
    }

    public static int getCount_500(){
        return count_500;
    }

    public static int getCount_200(){
        return count_200;
    }

    public static int getCount_100(){
        return count_100;
    }
}

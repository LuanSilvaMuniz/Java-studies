package week04_object_oriented_programming.day16.newNull;

public class Main {
    public static void main(String[] args){

        //new creates a new object
        Account ac1 = new Account();
        ac1.balance = 100;

        Account ac2 = ac1;
        ac2.balance = 500;
        System.out.println(ac1.balance); //500, they point to the same object

        //comparing
        Account a = new Account();
        Account b = new Account();
        a.balance = 10;
        b.balance = 10;

        System.out.println(a == b); //false, two different objects
        System.out.println(ac1 == ac2); //true, point to the same object
        System.out.println(a.equals(b));

        //Test
        Account x = new Account();
        x.balance = 10;
        Account y = x;
        x = null;
        System.out.println(y.balance);

        //Null
        Account ac3 = null;
        ac3.balance = 10; //NullPointerException
    }
}

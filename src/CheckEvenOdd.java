import org.w3c.dom.ls.LSOutput;

import java.sql.SQLOutput;


public class CheckEvenOdd {
    public  boolean iseven(int n){
        if(n%2==0){
            return true;
        }
        else{
        return false;
    }
    }
    public static void main(String [] args){
        CheckEvenOdd obj = new CheckEvenOdd();
        int num =15;
        if(obj.iseven(num)){
            System.out.println("true");
        }
        else {
                System.out.println("false");
    }

    }
}

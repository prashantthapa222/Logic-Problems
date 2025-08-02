import java.sql.SQLOutput;
import java.util.Scanner;

public class mulipleTable {
    public static void mul(int n){
        for(int i=1; i<=10 ; i++){
            System.out.println(n + " * " + i + " = " + n*i);
        }
    }
    public static void main(String [] args){
        int num;
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number to multiply: ");
        num = input.nextInt();
        mul(num);
    }
}

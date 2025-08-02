//You are given a cubic dice with 6 faces. All the individual faces have a number printed on them.
// The numbers are in the range of 1 to 6, like any ordinary dice.
// You will be provided with a face of this cube, your task is to guess the number on the opposite
// face of the cube.


 import java.util.Scanner;

//[Naive Approach] Using if-else Statement

//public  class DiceProblem {
//    public static int oppositeFaceOfDice(int n){
//        int result=-1;
//        if(n==1){
//            result = 6;
//        }else if(n==2){
//            result = 5;
//        }else if(n==3){
//            result = 4;
//        }else if(n==4){
//            result = 3;
//        }else if(n==5){
//            result = 2;
//        }else if(n==6){
//            result = 1;
//        }
//        else {
//            System.out.println("Wrong input!!");
//        }
//        return result;
//
//    }
//
//
//        public static  void main(String [] args) {
//            Scanner input = new Scanner(System.in);
//            System.out.print("Enter the dice number: ");
//            int num = input.nextInt();
//            System.out.println("The opposite side of dice number is "+ oppositeFaceOfDice(num));
//        }
//}

//[Expected Approach] Using Sum of Two Sides
public class DiceProblem{
    public static int OppostieFaceOfDice(int n){
        int result = 7-n;
        return result;

    }
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the dice number:  ");
        int num = input.nextInt();
        if(num <= 0|| num > 6){
            System.out.println("Input number does not exits in dice.");
        }
        System.out.print("Oppostie number of dice is "+ OppostieFaceOfDice(num));

    }
}




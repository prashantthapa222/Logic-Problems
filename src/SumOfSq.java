
//Program for Sum of squares of first n natural numbers
public class SumOfSq {
    public static int Sum(int n){
        int sum=0;
        for(int i=1;i<=n; i++){
            sum+=(i*i);

        }
        return sum;
    }
    public static void main(String [] args){
        int num=8;
        System.out.println(Sum(num));
    }
}

public class nth_term_of_AP {
    //[Naive Approach] - Using for Loop

//    public static int nthTermAP(int a1 , int a2 , int n){
//        int nthTerm = a1 , diff = a2 - a1;
//        for (int i=1 ; i<n ; i++){
//            nthTerm +=diff;
//        }
//        return nthTerm;
//    }
//    public static void main(String [] args){
//        int a1 = 2, a2 = 3 , n=4;
//        System.out.println(nthTermAP(a1,a2,n));
//
//    }

//    [Expected Approach] - Using the Formula for nth Term
    public static int nthTermAP(int a1, int a2 , int n ){
        return (a1+ (n-1)* (a2-a1));
    }
    public static void main(String [] args){
        int a1=2 , a2 = 3 , n= 4;
        System.out.println(nthTermAP(a1,a2,n));

    }
}

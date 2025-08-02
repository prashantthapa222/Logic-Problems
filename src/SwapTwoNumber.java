// Java Code to swap two numbers using third variable
//public class SwapTwoNumber {
//    public static void main(String[] args) {
//        int a = 2, b = 3;
//        System.out.println("a = " + a + " b = " + b);
//
//        // Swap a and b using temp variable
//        int temp = a;
//        a = b;
//        b = temp;
//
//        System.out.println("a = " + a + " b = " + b);
//    }
//}
// note: similar to other programming language in java does not have any build_in methods like swap()
// because it passes variables by value, not by reference , so changes inside a method can’t affect the original variables.
// But there is a built-in method for swapping elements in collections: Collections.swap(list, i, j);


// Java Code to swap two numbers using bitwise XOR

class SwapTwoNumber {
    public static void main(String[] args) {
        int a = 2, b = 3;
        System.out.println("a = " + a + " b = " + b);

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("a = " + a + " b = " + b);
    }
}
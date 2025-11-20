public class calc {

    public static void main(String[] args) {
        int a = 10;
        int b = 5;

        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));

        int x = 15;
        int y = 4;
        System.out.println("Post-increment a: " + (a++));
        System.out.println("Pre-decrement b: " + (--b));
        System.out.println("Post-increment x: " + (x++));
        System.out.println("Pre-decrement y: " + (--y));

        System.out.println("Post-decrement x: " + (x--));
        System.out.println("Pre-increment y: " + (++y));

        int m=6;
        --m;  // Pre-decrement
        System.out.println("Value of m after pre-decrement: " + m);

        int n = 8;
        n++;  // Post-increment
        System.out.println("Value of n after post-increment: " + n);

        int res = (a>b) ? a : b;
        System.out.println("Ternary Operator Result (max of a and b): " + res);

        String str1 = (a>b) ? "a is greater" : "b is greater";
        System.out.println(str1);

    }

}
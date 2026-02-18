public class Operator{
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int c = 30;
        System.out.println("Addition" + (a+b+c));
        System.out.println("Subtraction" + (a-b-c));
        System.out.println("Multiplication" + (a*b*c));
        System.out.println("Division" + (a/b/c));
        System.out.println("Greater" + (c>b));
        System.out.println("Lesser" + (a<b));
        System.out.println("&&" + (b>a && c>b));
        System.out.println("||" + (c>b || a>b));
        System.out.println("=" + (a=a));
        System.out.println("++" + (++a));
        System.out.println("--" + (--b));
        System.out.println("?" + (20/2==10));
        System.out.println("|" + (a<b | b>a));
        

    }
}
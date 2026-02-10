public class Main {
    public static void isEven(int a) {
        if (a%2 == 0) {
            System.out.println(+ a + " is even");
        } else {
            System.out.println(+ a + " is odd");
        }
        return;
    }

    public static void main(String[] args) {
        isEven(4);
    }
}
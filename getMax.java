public class Main {
    public static void getMax(int a, int b) {
        if (a>b) {
            System.out.println("the biggest number is " + a);
        } else {
            System.out.println("the biggest number is " + b);
        }
        return;
    }

    public static void main(String[] args) {
        getMax(1, 2);
    }
}
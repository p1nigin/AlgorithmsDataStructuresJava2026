import java.util.Scanner;

 class Task2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        while (in.hasNextInt()) {
            int n = in.nextInt();
            int m = in.nextInt();

            int perimeter = 2 * (n + m);
            int area = n * m;

            System.out.println(perimeter + " " + area);
        }
    }
}
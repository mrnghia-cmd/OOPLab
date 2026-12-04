package Lab01;

import java.util.Scanner;

public class StarTriangle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter height n: ");
        int n = scanner.nextInt();

        for (int i = 1; i <= n; i++) {
            // In khoảng trắng bên trái
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // In (2*i - 1) dấu sao
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
        scanner.close();
    }
}

import java.util.Scanner;

public class matrix {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Please provide the value of N as a command line argument ");
            return;
        }
        int N = Integer.parseInt(args[0]);
        int[][] matrix1 = new int[N][N];
        int[][] matrix2 = new int[N][N];
        int[][] Summatrix = new int[N][N];
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the elements of matrix 1");
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                matrix1[i][j] = scanner.nextInt();
            }
        }
        System.out.println("Enter the elements of matrix 2");
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                matrix2[i][j] = scanner.nextInt();
            }
        }

        System.out.println("Sum of the matrices:");
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                Summatrix[i][j] = matrix1[i][j] + matrix2[i][j];
                System.out.print(Summatrix[i][j] + " ");
            }
            System.out.println();
        }
        scanner.close();
    }
}
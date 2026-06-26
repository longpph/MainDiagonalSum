import java.util.Scanner;

public class MainDiagonalSum {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[][] matrix = new double[5][5];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print("Enter element in position [" + i + "][" + j + "]" );
                matrix[i][j] = scanner.nextDouble();
            }
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.print("\n");
        }
        int diagonalSum = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if(i==j){
                    diagonalSum += matrix[i][j];
                }
            }
        }
        System.out.println("Result: " + diagonalSum);
    }
}
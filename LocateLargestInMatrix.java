import java.util.Locale;
import java.util.Scanner;

public class Task3 {

    // returns row and col index of the biggest number
    public static int[] locateLargest(double[][] a) {
        int[] location = new int[]{0, 0};
        double max = a[0][0];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                if (a[i][j] > max) {
                    max = a[i][j];
                    location[0] = i; // row
                    location[1] = j; // column
                }
            }
        }

        return location;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // ondalik sayilarda nokta (.) kabul etmesi icin
        input.useLocale(Locale.US);

        // take row and column count
        System.out.print("Enter the number of rows and columns of the array: ");
        int rows = input.nextInt();
        int cols = input.nextInt();

        double[][] arr = new double[rows][cols];

        // read array values
        System.out.println("Enter the array:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = input.nextDouble();
            }
        }

        int[] loc = locateLargest(arr);

        System.out.println("The location of the largest element is at (" + loc[0] + ", " + loc[1] + ")");

        input.close();
    }
}
import java.util.Scanner;

public class Secondlargest {
    public static void main(String[] args) {
        int[] A = new int[5];
        int largest = A[0];
        int secondlargest = Integer.MIN_VALUE;
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < A.length; i++) {
            A[i] = sc.nextInt();
        }
        for (int i = 0; i < A.length; i++) {
            if (A[i] > largest) {
                secondlargest = largest;
                largest = A[i];
            }

            else if (A[i] > secondlargest && A[i] != largest) {
                secondlargest = A[i];
            }
        }
        System.out.println("Second largest is:" + secondlargest);
        sc.close();

    }
}
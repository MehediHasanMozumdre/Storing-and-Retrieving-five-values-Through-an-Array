import java.util.Scanner;

public class ArrayStorage {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] data = new int[5];

        System.out.println("Enter five values:");
        for (int index = 0; index < data.length; index++) {
            data[index] = input.nextInt();
        }

        System.out.println("Stored values:");
        for (int value : data) {
            System.out.println(value);
        }

        input.close();
    }
}
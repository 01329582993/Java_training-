import java.util.Arrays;
import java.util.Scanner;

public class task2 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        int[] numbers = new int[5];

        for(int i=0; i<numbers.length; i++){
            numbers[i] = scan.nextInt();
        }
        double average = Arrays.stream(numbers).average().orElse(0.0);
        System.out.println("The average is : " + average);
    }
}

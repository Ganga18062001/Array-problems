package array;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class calculate_average {
    public static void main(String[] args) {


        int[] arr = {10,20,30,40,50};
        int avg = 0;
        int sum = 0;

        for (int i = 0; i <= arr.length-1; i++) {

            sum += arr[i];

        }
        avg = sum / arr.length;
        System.out.println("Average of array is : " +avg);

    }
}
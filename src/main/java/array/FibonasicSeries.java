package array;

public class FibonasicSeries {
    public static void main(String[] args) {

        int num1 = 0;
        int num2 = 1;
        int times = 10;
        System.out.print(num1+","+ num2);

        for(int i=3;i<=times;i++){
            int sum = num1 + num2;
            System.out.print(","+sum);
            num1 = num2;
            num2 = sum;
        }
    }
}

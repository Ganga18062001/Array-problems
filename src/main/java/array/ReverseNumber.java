package array;

public class ReverseNumber {
    public static void main(String[] args) {
        int num = 2150;
        int reverse = 0;

        while(num > 0){

            int reminder = num % 10;
            reverse = reverse * 10 + reminder;
            num = num / 10;
        }
        System.out.println(reverse);
    }
}

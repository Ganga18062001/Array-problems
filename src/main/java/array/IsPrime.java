package array;

public class IsPrime {
    public static void main(String[] args) {
        int num = 97;

        if(num<2){
            System.out.println("It is not prime number");
        }

        for (int i = 2; i < num; i++) {
            if (num % 2 ==0){
                System.out.println("It is not a prime number");
                break;
            }else {
                System.out.println(num+" is prime number");
                break;

            }

        }
    }
}

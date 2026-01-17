package array;

public class Palinndrome {
    public static void main(String[] args) {

        int num = 54345;
        int originalNum = num;
        int reverseNum = 0;

        while (num > 0){

            int reminder = num%10;
            reverseNum = reverseNum * 10 + reminder;
            num = num / 10;


        }
        if(originalNum == reverseNum){
            System.out.println("Number is polindrome");
        }else{
            System.out.println("Number is not polindrome");
        }
    }
}

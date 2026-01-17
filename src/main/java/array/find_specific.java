package array;

public class find_specific {
    public static void main(String[] args) {

        int[] arr = {10,20,30,50,97};
        int target = 97;

        for (int i = 0; i < arr.length; i++) {

            if(arr[i]== target){
                System.out.println(true);
                System.out.println("value is present at "+i +" index of the array that is " +arr[i] );
            }

        }
    }
}
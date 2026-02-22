package array;

public class Missing_element {
    public static void main(String[] args) {
        int arr[] = {1,2,5,7,8,10};

        for (int i = 0; i < arr.length-1; i++) {
            if(arr[i+1]-arr[i] != 1){
                System.out.println("Missing elemnt is "+(arr[i]+1));
            }
            if(arr[i+1]-arr[i] == 3){
                System.out.println("Missing elemnt is : "+(arr[i+1]-1));
            }
        }
    }
}

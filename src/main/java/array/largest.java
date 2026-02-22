package array;

public class largest {
    public static void main(String[] args) {
        int arr[] = {10,2,3,4,50};
        int largest = 0;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>largest){
                largest = arr[i];
            }
        }
        System.out.println(largest);
    }
}

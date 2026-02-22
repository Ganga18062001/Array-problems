package array;

public class Subset_of_array {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};

        for (int i = 0; i < arr.length - 1; i++) {
            int index = 0;
            if(i==index){
                for (int j = 0; j <= index ; j++) {
                    System.out.print(arr[i]);

                }
                index++;
            }
//            index++;
        }

    }
}

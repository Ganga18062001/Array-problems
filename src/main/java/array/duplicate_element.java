package array;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class duplicate_element {
    public static void main(String[] args) {

        int[] arr = {1,2,3,2,3,1,5,6,6};
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if(arr[i] == arr[j]){
                    System.out.println(arr[i]);
                    break;

                }

            }

        }

    }
}
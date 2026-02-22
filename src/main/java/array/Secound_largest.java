package array;

class SecoundLargest{
    int arr[] = {9,3,4,7,88,99};
    int secoundLar = arr[0];
    int largest = arr[0];

   SecoundLargest(){
       for (int i = 1;i<arr.length;i++){
           if (arr[i]>largest){
               secoundLar = largest;
               largest = arr[i];
           } else if (arr[i]>secoundLar && arr[i] != largest) {
               secoundLar = arr[i];

           }

       }
       System.out.println("secound largets is : "+secoundLar);
   }
}
public class Secound_largest {
    public static void main(String[] args) {
        SecoundLargest secoundLargest = new SecoundLargest();

    }

}

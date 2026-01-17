public class AdjecentEvenOddSwap {
    public static void main(String[] args) {

        int[] arr = {1,2,5,5,6,6,2,1,4};

        for (int i = 0; i < arr.length-1; i++) {
            if((arr[i]%2==0&&arr[i+1]%2==1)||(arr[i]%2==1 && arr[i+1]%2==0)){
                int temp = arr[i];
                arr[i] = arr[i+1];
                arr[i+1] = temp;
                i++;
            }
        }
        for(int k : arr){
            System.out.print(k+" ");
        }
    }

}

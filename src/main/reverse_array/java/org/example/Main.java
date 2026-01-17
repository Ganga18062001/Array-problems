package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50};
        for (int i = 0; i < arr.length-1; i++) {
            for(int j = i+1;j< arr.length;j++){

                if(arr[i]>arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
        }

        }
        for(int j : arr){
            System.out.print(j +" ");
        }
    }
}
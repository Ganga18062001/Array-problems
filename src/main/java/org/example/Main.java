package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Sorting String");

        String[] arr = {"Banana","apple","app","app","Mango","grapes"};

        for (int i = 0; i < arr.length-1; i++) {
            for(int j = i+1;j< arr.length;j++){

                if(arr[i].compareToIgnoreCase(arr[j])>0){
                    String temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }

            }

        }
        for(int k = 0;k<arr.length;k++){
            System.out.print(arr[k] +" ");
        }
    }
}
package array;

public class Solution {

        public static void main(String[] args) {
            int[] nums = {1,2,3,4,5,6,7};
            int k = 3;
            int n = nums.length;
            k = k % n;
            int[] newArr  = new int[n];

            for(int i = 0;i<n;i++){
                newArr[(i+k)%n] = nums[i];


            }
            for(int i = 0;i<n;i++){
                 nums[i] = newArr[i];
                System.out.print(nums[i] +" ");



            }

        }
    }


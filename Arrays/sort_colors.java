//Leetcode 75
class Solution {
    public void sortColors(int[] nums) {
        for(int i=0; i<nums.length; i++){            // the J repeates the swaping technique till the array get soted 
            for(int j=0; j<nums.length-i-1; j++){   //J always start from 0 and end with size-i-1 bcz, after iterating all the element in the array we  1 sorted element
                if(nums[j]>nums[j+1]){             // the element present in j is grater than j+1 th elemts then swap those elements
                    int temp=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;
                }
            }
        }


    }
}

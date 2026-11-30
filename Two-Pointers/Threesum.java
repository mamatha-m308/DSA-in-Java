//LC 15

import java.util.*;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        Set<List<Integer>> result = new HashSet<>();           //create an empty list to store the final list items [[],[]]

        for (int i = 0; i < nums.length - 2; i++) {           //i start from index 1 to nums.length-2, this is for 1st element 

            Set<Integer> seen = new HashSet<>();              //create an empty set used to storr complement(only unique values no duplication)

            for (int j = i + 1; j < nums.length; j++) {       //this is for second element

                int complement = -(nums[i] + nums[j]);        //used to find the third element

                if (seen.contains(complement)) {             //to check whether the complement present inside the set if yes the 3rd element was found 

                    List<Integer> temp = Arrays.asList(     //here i,j,complement are stored in temp as list
                        nums[i], nums[j], complement
                    );

                    Collections.sort(temp);                 //the list(temp) will get sorted to avoid duplication
                    result.add(temp);                       //added to result(list)
                }

                seen.add(nums[j]);                          //the j will added to set 
            }
        }

        return new ArrayList<>(result);                       // return the final arraylist
    }
}

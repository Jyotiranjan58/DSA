/*
540. Single Element in a Sorted Array

You are given a sorted array consisting of only integers 
where every element appears exactly twice, 
except for one element which appears exactly once.

Return the single element that appears only once.

Your solution must run in O(log n) time and O(1) space.

Example 1:
Input: nums = [1,1,2,3,3,4,4,8,8]
Output: 2
Example 2:
Input: nums = [3,3,7,7,10,11,11]
Output: 10

O(log n)

*/

public class Single_Element_in_a_Sorted_Array {
    public int singleNonDuplicate(int[] nums) {
        int s = 0;
        int e = nums.length - 1;
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (s == e) {
                return nums[s];
            }
            int currValue = nums[mid];
            int prevValue = -1;
            if (mid - 1 >= 0) {
                prevValue = nums[mid - 1];
            }
            int nextValue = -1;
            if (mid + 1 < nums.length) {
                nextValue = nums[mid + 1];
            }
            if (currValue != prevValue && currValue != nextValue) {
                return currValue;
            }
            if (currValue != prevValue && currValue == nextValue) {
                int startingIndexOfPair = mid;
                if ((startingIndexOfPair & 1) == 1) {
                    e = mid - 1;
                } else {
                    s = mid + 1;
                }
            } else if (currValue == prevValue && currValue != nextValue) {
                int endingIndexOfPair = mid;
                if ((endingIndexOfPair & 1) == 1) {
                    s = mid + 1;

                } else {
                    e = mid - 1;
                }
            }
        }
        return -1;
    }
}

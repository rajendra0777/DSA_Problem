/*
Approach: Recursion + BackTracking
TC: 2^n
SC: O(n) + O(n)
*/

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> temp = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();

        subset(nums, 0, temp, result);
        return result;
        
    }

    private void subset(int [] arr, int index, List<Integer>  temp, List<List<Integer>> result){
        if(index == arr.length){
            result.add(new ArrayList<>(temp));
            return;
        }

        temp.add(arr[index]);
        subset(arr, index+1, temp, result);
        temp.remove(temp.size()-1);
        subset(arr, index+1, temp, result);
    }
}
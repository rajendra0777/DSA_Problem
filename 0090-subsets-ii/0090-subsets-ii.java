/*
Approach : Recursion + Backtracking
TC: O(2^n) // generate all possible set
insert into set(result) : O(x)// x -avg size

SC: O(2^n * x)
*/

class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<Integer> temp = new ArrayList<>();
        Set<List<Integer>> result = new HashSet<>();
        Arrays.sort(nums);
        solve(nums, 0, temp, result);
        return new ArrayList<>(result);
    }

    private void solve(int[] arr, int index, List<Integer> temp, Set<List<Integer>> result) {
        if (index == arr.length) {
            result.add(new ArrayList<>(temp));
            return;
        }
            temp.add(arr[index]);
            solve(arr, index + 1, temp, result);
            temp.remove(temp.size() - 1);
            solve(arr, index + 1, temp, result);
        }
    
}
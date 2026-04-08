class Solution {

    int[] nums;
    int target;
    List<List<Integer>> combos;

    private void trySum(int index, int sum, List<Integer> history) {
        for(int i=index;i<nums.length;i++) {
            int newSum = sum + nums[i];
            if(newSum > target) {
                break;
            }
            else if (newSum == target) {
                List<Integer> newList = new ArrayList<Integer>();
                newList.addAll(history);
                newList.add(nums[i]);
                combos.add(newList);
            }
            else {
                List<Integer> newList = new ArrayList<Integer>();
                newList.addAll(history);
                newList.add(nums[i]);
                trySum(i, newSum, newList);
            }
        }
    }

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        Arrays.sort(nums);
        this.nums = nums;
        this.target = target;
        this.combos = new ArrayList<List<Integer>>();
        trySum(0,0,new ArrayList<Integer>());
        return combos;
    }
}

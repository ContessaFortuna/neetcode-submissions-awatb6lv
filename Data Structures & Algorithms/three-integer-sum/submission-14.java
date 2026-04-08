class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int a, b, sum;
        Arrays.sort(nums);
        List<List<Integer>> triplets = new ArrayList<List<Integer>>();
        for(int i=0;i<nums.length-2;i++) {
            // no repeat first number
            if(i>0 && nums[i] == nums[i-1]) {
                continue;
            }
            a = i+1;
            b = nums.length-1;
            sum = -(nums[i]);
            // sliding pointers
            while(a < b) {
                if(nums[a] + nums[b] == sum) {
                    triplets.add(Arrays.asList(nums[i], nums[a], nums[b]));
                    do {
                        a++;
                    } while(a < b && nums[a] == nums[a-1]);
                    do {
                        b--;
                    } while(a < b && nums[b] == nums[b+1]);
                } else if(nums[a] + nums[b] < sum) {
                    a++;
                } else {
                    b--;
                }
            }
        }
        return triplets;
    }
}
class Solution {
    public int findMin(int[] nums) {
        int a, b, mid;
        // find rotation point
        a = 0;
        b = nums.length-1;
        while(b > (a+1)) {
            System.out.println(a + ", " + b);
            mid = (a + b)/2;
            if(nums[mid] > nums[b]) {
                a = mid;
            } else {
                b = mid;
            }
        }
        return Math.min(nums[a],nums[b]);
    }
}

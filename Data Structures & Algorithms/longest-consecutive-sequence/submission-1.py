class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        cons = {}
        for num in nums:
            i = 1
            n = 1
            while(num - n in cons):
                i+=1
                n+=1
            n = 1
            while(num + n in cons):
                i+=1
                n+=1
            cons[num] = i
        return max(cons.values()) if cons else 0
class Solution:
    def maxArea(self, heights: List[int]) -> int:
        maxA = 0
        idx0 = 0
        idx1 = len(heights)-1
        while(idx0 < idx1):
            n1 = heights[idx0]
            n2 = heights[idx1]
            maxA = max(maxA, (idx1 - idx0)*min(n1,n2))
            if(n1 > n2):
                idx1-=1
            else:
                idx0+=1
        return maxA

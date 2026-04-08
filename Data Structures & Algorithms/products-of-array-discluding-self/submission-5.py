class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        prod = 1
        zeroFlag = 0
        for item in nums:
            if item == 0:
                zeroFlag += 1
            else:
                prod*=item
        output = []
        for item in nums:
            if zeroFlag>1 or (zeroFlag == 1 and item != 0):
                output.append(0)
            elif zeroFlag == 1:
                output.append(prod)
            else:
                output.append(int(prod/item))
        return output
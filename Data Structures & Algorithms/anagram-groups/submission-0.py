class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        anaDict = {}
        for index, item in enumerate(strs):
            alpha = ''.join(sorted(item))
            if alpha in anaDict:
                anaDict[alpha].append(item)
            else:
                anaDict[alpha] = [item]
        return anaDict.values()
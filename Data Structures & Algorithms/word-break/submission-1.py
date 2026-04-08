class Solution:
    def wordBreak(self, s: str, wordDict: List[str]) -> bool:
        visited = set()
        def recBreak(s):
            if s == "":
                return True
            if s in visited:
                return False
            visited.add(s)
            canBreak = False
            for word in wordDict:
                print(s[0:len(word)]+" "+word)
                if s[0:len(word)] == word:
                    canBreak = canBreak or recBreak(s[len(word):])
            return canBreak
        return recBreak(s)
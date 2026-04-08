class Solution:

    def encode(self, strs: List[str]) -> str:
        encoded = ""
        for string in strs:
            encoded+=str(len(string))+"_"+string
            print(encoded)
        return encoded
    def decode(self, s: str) -> List[str]:
        decoded = []
        idx = 0
        while idx<len(s):
            underscoreIndex = s.index("_",idx)
            currentLen = int(s[idx:underscoreIndex])
            decoded.append(s[underscoreIndex+1:underscoreIndex+currentLen+1])
            idx = underscoreIndex + currentLen + 1
        return decoded

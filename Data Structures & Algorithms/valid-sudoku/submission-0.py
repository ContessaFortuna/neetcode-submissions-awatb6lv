class Solution:
    def isValidSudoku(self, board: List[List[str]]) -> bool:
        for i in range(len(board)):
            # row check
            row = set()
            col = set()
            box = set()
            for j in range(len(board[0])):
                n = board[i][j]
                # row
                if n != '.' and n in row:
                    return False
                row.add(n)
                n = board[j][i]
                # col
                if n != '.' and n in col:
                    return False
                col.add(n)
                # box
                n = board[((j//3)+3*(i%3))][((j%3)+3*(i//3))]
                if n != '.' and n in box:
                    return False
                box.add(n)
        return True
            
            
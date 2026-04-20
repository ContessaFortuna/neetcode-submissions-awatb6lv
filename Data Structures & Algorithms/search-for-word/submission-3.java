class Solution {
    private boolean search(char[][] board, int[][] positions, String word, boolean found) {
        if(positions.length == word.length()) {
            return true;
        }
        int[] nextPos = new int[] {0, 0};
        for(int i=0;i<4;i++) {
            // get all 4 cardinal directions
            int[] lastPos = positions[positions.length-1];
            nextPos[0] = Math.clamp(lastPos[0] + ((i+1)%2) * (1 - i), 0, board.length-1);
            nextPos[1] = Math.clamp(lastPos[1] + (i%2) * (2 - i), 0, board[0].length-1);
            boolean seen = false;
            for(int j=0;j<positions.length;j++) {
                if(positions[j][0] == nextPos[0] && positions[j][1] == nextPos[1]) {
                    seen = true;
                    break;
                }
            }
            if(!found && !seen && (board[nextPos[0]][nextPos[1]]==word.charAt(positions.length))) {
                int[][] newPositions = Arrays.copyOf(positions, positions.length+1);
                newPositions[positions.length] = nextPos;
                found = found || search(board, newPositions, word, found);
            }
        }
        return found;
    }
    public boolean exist(char[][] board, String word) {
        for(int i=0;i<board.length;i++) {
            for(int j=0;j<board[0].length;j++) {
                if(board[i][j] == word.charAt(0)) {
                    if(search(board,new int[][] { {i, j} }, word, false )) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}

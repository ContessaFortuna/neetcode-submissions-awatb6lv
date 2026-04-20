class Solution {
    class WordNode {
        private Map<Character,WordNode> children;
        private boolean isWord;

        public WordNode(boolean isWord) {
            this.isWord = isWord;
            this.children = new HashMap<Character,WordNode>();
        }

        public WordNode getChild(Character c) {
            return children.get(c);
        }

        public boolean hasChild(Character c) {
            return children.containsKey(c);
        }

        public void removeChild(Character c) {
            children.remove(c);
        }

        public WordNode addChild(Character c, WordNode node) {
            children.put(c, node);
            return node;
        }

        public void addWord(String word) {
            WordNode next;
            if(word.length() == 0) {
                isWord = true;
                return;
            }
            char c = word.charAt(0);
            if(hasChild(c)) {
                next = getChild(c);
                next.addWord(word.substring(1));
            }
            else {
                next = addChild(c, new WordNode(false));
                next.addWord(word.substring(1));
            }
        }

        public void deleteWord(String word) {
            if (word.isEmpty()) return;
            char c = word.charAt(0);
            WordNode child = getChild(c);
            if(child != null) {
                if(word.length() > 1) {
                    child.deleteWord(word.substring(1));
                } else {
                    child.isWord = false;
                }
                if(child.children.isEmpty() && !child.isWord) {
                    removeChild(c);
                }
            }
        }

        public boolean isWord() {
            return isWord;
        }

    }

    private void search (WordNode root, char[][] board, int r, int c, String currentWord, WordNode current, List<String> found) {
        if(current == null) return;
        
        if(current.isWord()) {
            found.add(currentWord);
            root.deleteWord(currentWord);
        }
        
        char temp = board[r][c];
        board[r][c] = '#';
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        
        for(int i=0; i<4; i++) {
            int nr = r + dr[i];
            int nc = c + dc[i];
            
            if(nr >= 0 && nr < board.length && nc >= 0 && nc < board[0].length && board[nr][nc] != '#') {
                char nextChar = board[nr][nc];
                WordNode nextNode = current.getChild(nextChar);
                if(nextNode != null) {
                    search(root, board, nr, nc, currentWord + nextChar, nextNode, found);
                }
            }
        }
        board[r][c] = temp;
    }

    public List<String> findWords(char[][] board, String[] words) {

        WordNode root = new WordNode(false);
        List<String> found = new ArrayList<String>();
        for(String word : words) {
            root.addWord(word);
        }
        // traverse board
        for(int i=0;i<board.length;i++) {
            for(int j=0;j<board[0].length;j++) {
                char currentChar = board[i][j];
                WordNode startNode = root.getChild(currentChar);
                if(startNode != null) {
                    search(root, board, i, j, "" + currentChar, startNode, found);
                }
            }
        }
        return found;
    }
}


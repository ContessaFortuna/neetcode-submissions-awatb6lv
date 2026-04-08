class PrefixTree {

    private HashMap root;
    public PrefixTree() {
        root = new HashMap<Character,HashMap>();
    }

    public void insert(String word) {
        Map<Character,HashMap> currentNode = root;
        for(int i=0;i<word.length();i++) {
            Character c = word.charAt(i);
            if(currentNode.containsKey(c)) {
                currentNode = currentNode.get(c);
            }
            else {
                HashMap next = new HashMap<Character,HashMap>();
                currentNode.put(c,next);
                currentNode = next;
            }
        }
        currentNode.put('!',new HashMap<Character,HashMap>());
    }

    public boolean search(String word) {
        Map<Character,Map> currentNode = root;
        for(int i=0;i<word.length();i++) {
            Character c = word.charAt(i);
            if(currentNode.containsKey(c)) {
                currentNode = currentNode.get(c);
            }
            else {
                return false;
            }
        }
        return currentNode.containsKey('!');
    }

    public boolean startsWith(String prefix) {
        Map<Character,Map> currentNode = root;
        for(int i=0;i<prefix.length();i++) {
            Character c = prefix.charAt(i);
            if(currentNode.containsKey(c)) {
                currentNode = currentNode.get(c);
            }
            else {
                return false;
            }
        }
        return true;
    }
}

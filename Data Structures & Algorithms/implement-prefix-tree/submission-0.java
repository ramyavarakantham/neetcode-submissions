class PrefixTree {
    class Node{
        Node[] chars;
        boolean isWord;

        Node(){
            this.chars = new Node[26];
            this.isWord = false;
        }
    }

    Node root;

    public PrefixTree() {
        this.root = new Node();
    }

    public void insert(String word) {
        Node curr = root;
        char[] wordArr = word.toCharArray();
        for(char c:wordArr){
            int pos = c-'a';
            if(curr.chars[pos] == null){
                curr.chars[pos] = new Node();
            }
            curr = curr.chars[pos];
        }
        curr.isWord = true;

    }

    public boolean search(String word) {
        Node curr = root;
        char[] wordArr = word.toCharArray();
        for(char c : wordArr){
            int pos = c-'a';
            if(curr.chars[pos] == null){
                return false;
            }
            curr = curr.chars[pos];
        }
        return curr.isWord;

    }

    public boolean startsWith(String prefix) {
                Node curr = root;
        char[] wordArr = prefix.toCharArray();
        for(char c : wordArr){
            int pos = c-'a';
            if(curr.chars[pos] == null){
                return false;
            }
            curr = curr.chars[pos];
        }
        return true;

    }
}

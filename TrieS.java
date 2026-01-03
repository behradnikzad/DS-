class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isfinish;
}

class Trie {
    TrieNode root;

    Trie() {
        root = new TrieNode();
    }

    void insert(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new TrieNode();
            }
            node = node.children[idx];
        }
        node.isfinish = true;
    }

    boolean search(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null) {
                return false;
            }
            node = node.children[idx];
        }
        return node.isfinish;
    }

    void delete(String word) {
        delete(root, word, 0);
    }

    boolean delete(TrieNode node, String word, int i) {
        if (i == word.length()) {
            if (!node.isfinish) return false;
            node.isfinish = false;
            return isEmpty(node);
        }

        int idx = word.charAt(i) - 'a';
        if (node.children[idx] == null) return false;

        boolean isdeleting = delete(node.children[idx], word, i + 1);

        if (isdeleting) {
            node.children[idx] = null;
            return !node.isfinish && isEmpty(node);
        }

        return false;
    }

    boolean isEmpty(TrieNode node) {
        for (TrieNode child : node.children) {
            if (child != null) {
                return false;
            }
        }
        return true;
    }
}


public class TrieS {

    public static void main(String[] args) {
	    Trie trie = new Trie();
        trie.insert("ds");
        trie.insert("salam");
        System.out.println(trie.search("salam"));
        trie.delete("salam");
        System.out.println(trie.search("salam"));
    }
}

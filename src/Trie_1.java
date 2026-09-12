public class Trie_1 {
    static class Node {
        Node[] children;
        boolean eow;

        public Node() {
            children = new Node[26];
            for (int i=0; i < 26; i++) {
                children[i] = null;
            }
            eow = false;
        }
    }
    public static Node root = new Node();

//   public static int count = 0;

    public static int insert(String word) {
        Node curr = root;
        int count = 0;
        for (int i=0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
                count++;
            }
            if (i == word.length()-1) {
                curr.children[idx].eow = true;
            }
            curr = curr.children[idx];
        }
        return count;
    }

    public static boolean search(String key) {
        Node curr = root;
        for (int i=0; i < key.length(); i++) {
            int idx = key.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                return false;
            }
            if ((i == key.length()-1) && curr.children[idx].eow == false) {
                return false;
            }
            curr = curr.children[idx];
        }
        return true;
    }

    public static boolean wordBreak(String key) {
        if (key.length() == 0) {
            return true;
        }
        for (int i=1; i <= key.length(); i++) {
            String firstPart = key.substring(0,i);
            String secondPart = key.substring(i);
            if (search(firstPart) && wordBreak(secondPart)) {
                return true;
            }
        }
        return false;
    }

    public static boolean startsWith(String prefix) {
        Node curr = root;
        for (int i=0; i < prefix.length(); i++) {
            int idx = prefix.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                return false;
            }
            curr = curr.children[idx];
        }
        return true;
    }

    public static String ans = "";
    public static void longestWordWithAllPrefixes(Node root, StringBuilder temp) {
        if (root == null) {
            return;
        }
        for (int i=0; i < 26; i++) {
            if (root.children[i] != null && root.children[i].eow == true) {
                temp.append((char)(i+'a'));
                if (temp.length() > ans.length()) {
                    ans = temp.toString();
                }
                longestWordWithAllPrefixes(root.children[i], temp);
                temp.deleteCharAt(temp.length()-1);
            }
        }
    }

    public static void main(String[] args) {
//        String[] words = {"i", "like", "sam", "samsung", "mobile", "kuldeep"};
//        String key = "ilikesamsung";
//        for (int i=0; i < words.length; i++) {
//            insert(words[i]);
//        }
//        System.out.println(wordBreak(key));
//        System.out.println(startsWith("mobe"));

//      count unique substrings of a string
        String str = "ababa";
        int totalCount = 0;
        for (int i=0; i < str.length(); i++) {
            String suffix = str.substring(i);
            totalCount += insert(suffix);
        }
        System.out.println(totalCount+1);

        String[] words = {"a", "banana", "app", "appl", "ap", "apply", "apple"};
        for (int i=0; i < words.length; i++) {
            insert(words[i]);
        }

        longestWordWithAllPrefixes(root, new StringBuilder(""));
        System.out.println(ans);
    }
}

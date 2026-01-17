package dsa;

class TrieTree {
   static class TrieNode{
	   TrieNode[] children=new TrieNode[26];
	   boolean isEndOfWord;
   }
   private TrieNode root;
   TrieTree() {
	   root=new TrieNode();
   }
   //Insert word
   void insert(String word) {
	   TrieNode current=root;
	   for(char ch:word.toCharArray()) {
		   int index=ch-'a';
		   if(current.children[index]==null) 
			   current.children[index]=new TrieNode();
		   current=current.children[index];  
	   }
	   current.isEndOfWord=true;
   }
   boolean search(String word) {
	   TrieNode current =root;
	   for(char ch:word.toCharArray()) {
		   int index =ch-'a';
		   if(current.children[index]==null) 
			   return false;
		   current=current.children[index];  
	   }
	   return current.isEndOfWord;   
   }
   public static void main(String[] args) {
	   TrieTree trie=new TrieTree();
	   trie.insert("apple");
	   trie.insert("app");
	   trie.insert("bat");
	   System.out.println(trie.search("app"));//true
	   System.out.println(trie.search("apple"));//true
	   System.out.println(trie.search("appl"));//false
	   System.out.println(trie.search("bat"));//true
	   
   }
}

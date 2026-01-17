package dsa;

class treetraverse {
    static class Node{
    	int data;
    	Node left,right;
    	Node(int data){
    		this.data=data;
    		left=right=null;
    	}
    }
    static void inorder(Node root) {
    	if(root!=null) {
    		inorder(root.left);
    		System.out.print(root.data+"");
    		inorder(root.right);
    			
    	}
    }
    static void preorder(Node root) {
    	if(root!=null) {
    		System.out.print(root.data+"");
    		preorder(root.left);		
    		preorder(root.right); 		
    	}
    }
    static void postorder(Node root) {
    	if(root!=null) {
    		postorder(root.left);
    		postorder(root.right);
    		System.out.print(root.data+"");    		
    	}
    }
    public static void main(String[] arg) {
    	Node root=new Node(1);
    	root.left=new Node(2);
    	root.right=new Node(3);
    	root.left.left=new Node(4);
    	root.left.right=new Node(5);
    	System.out.println("\nInorder: ");
    	inorder(root);
    	System.out.println("\npreorder: ");
         preorder(root);
    	System.out.println("\npostorder: ");
    	postorder(root);
    }
}

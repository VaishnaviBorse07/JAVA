package dsa;

class CycleDetection{
	static boolean hascycle(Node head) {
		Node slow=head;
		Node fast=head;
		while(fast!=null&&fast.next!=null) {
			slow=slow.next;
			fast=fast.next.next;
			if(slow==fast) {
				return true;
			}
		}
		return false;
	}
	public static void main(String[] arg) {
		Node head=new Node(1);
		head.next=new Node(2);
		head.next.next=new Node(3);
		head.next.next.next=new Node(4);
		head.next.next.next.next=head.next;
		System.out.print("Cycle Present:"+hascycle(head));
	}
}


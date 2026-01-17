package dsa;
class FindCycleStart{
   static Node detectstartcycle(Node head){
	   Node slow=head;
	   Node fast=head;
	   boolean hasCycle=false;
	   while(fast!=null&&fast.next!=null) {
			slow=slow.next;
			fast=fast.next.next;
			if(slow==fast) {
				hasCycle=true;
				break;
			}
		}
	   if(!hasCycle)return null;
	   //Find start of cycle
	   slow=head;
	   while(slow!=fast) {
		   slow=slow.next;
		   fast=fast.next;
	   }
	return slow;
	 
   }
   public static void main(String arg[]) {
	   Node head=new Node(10);
	   Node n2=new Node(20);
	   Node n3=new Node(30);
	   Node n4=new Node(40);
	   head.next=n2;
	   n2.next=n3;
	   n3.next=n4;
	   n4.next=n2;//Cycle starts at 20
	   Node cycleStart=detectstartcycle(head);
	   if(cycleStart!=null) {
		   System.out.println("Cycle starts at:"+cycleStart.data);
	   }
	   else
		   System.out.println("No Cycle");	   
   }

}

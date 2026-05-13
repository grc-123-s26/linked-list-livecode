public class Practice {
    public static void main(String[] args) {
        //creating the circle that holds the data
        ListNode myNode = new ListNode();
        //putting the data into the circle
        myNode.data ='x';
        
        ListNode anotherNode = new ListNode();
        anotherNode.data ='t';
        //drawing the arrow to point to the next node
        myNode.next = anotherNode;

        ListNode moreNode = new ListNode();
        moreNode.data = 'r';
        anotherNode.next =moreNode;

        ListNode coolNode = new ListNode();
        coolNode.data = 'w';
        coolNode.next =myNode;

        ListNode extra = moreNode;
        moreNode.data = 'e';

       
        ListNode hello = new ListNode();
        hello.data = 'x';
        extra.next =hello;




        //int xCount = countX(coolNode);
        //System.out.println(xCount);

        ListNode newHead = removeAt(coolNode, 0);
        printList(newHead);
    }   

    public static void printList(ListNode head){
         //kepp track of current stating at head
        ListNode current = head;
         //until end of list
        while(current!=null){
            // print out data at current
            System.out.println(current.data);
            // move current to the next node
            current=current.next;
        }
    }
    //count how many nodes hold an x
    public static int countX(ListNode head){
       int count =0;
       ListNode current = head;

       while(current!=null){
        if(current.data == 'x'){
            count++;
        }
        current = current.next;
       }
       return count;

    }
    //Remove the node at removeIndex and return the head of the list
    public static ListNode removeAt(ListNode head, int removeIndex){
        if(removeIndex== 0){
            return head.next;
        }
        ListNode current = head;

        for( int i=0; i<removeIndex-1; i++){
            current = current.next;
        }
        //removes 
        current.next = current.next.next;
        return head;
    }

}













/*Linked List are made out of nodes that holds values
-each node has data and a next pointer
-can have duplicate data in linked-list
-head: first node in the list
-tail: last node in the list 
-node after the tail is null
-linked list uses while loops
 */
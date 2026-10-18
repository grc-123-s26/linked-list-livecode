public class Practice {
    public static void main(String[] args) {
        ListNode myNode = new ListNode();
        myNode.data = 'x';
        // System.out.println(myNode.data); //prints x

        ListNode anotherNode = new ListNode();
        anotherNode.data = 't';
        myNode.next = anotherNode; //points to anotherNode

        ListNode moreNode = new ListNode();
        moreNode.data = 'r';
        anotherNode.next = moreNode; //points to moreNode

        ListNode coolNode = new ListNode();
        coolNode.data = 'w';
        coolNode.next = myNode; //points to myNode

        ListNode extra = moreNode;
        moreNode.data = 'e';
        //System.out.println(extra.data);

        ListNode hello = new ListNode();
        hello.data = 'x';
        


        //System.out.println(myNode.next.data);
        //System.out.println(myNode.next.next.data);

        // printList(coolNode); //using the method to print in order

        // int xCount = countX(coolNode);
        // System.out.println(xCount);

        ListNode newHead = removeAt(coolNode, 2);
        printList(newHead);
        
    }

    public static void printList(ListNode head) {
        //keep track of current, starting at head
        ListNode current = head;
        //until end of list
        while(current != null) {
            //print out data at current
            System.out.println(current.data);
            //move current to the next node
            current = current.next;
        }
    }

    //how many nodes hold an x
    public static int countX(ListNode head) {
        int count = 0;
        ListNode current = head;
        while(current != null) {
            if(current.data == 'x') {
                count++;
            }
            current = current.next; //WATCH FOR THIS! IT'LL BREAK STUFF
        }
        return count;
    }

    //remove the node at removeIndex, and return the head of hte list
    //ex:
    // e -> t -> k -> y
    // removeindex 2
    // e -> t -> y 

    public static ListNode removeAt(ListNode head, int removeIndex) {
        if(removeIndex == 0) {
            return head.next;
        }

        ListNode current = head;
        for (int i = 0; i < removeIndex - 1; i++) { //gets us to 't'
            current = current.next;                        
        }

        current.next = current.next.next;

        return head;

        
    }
}



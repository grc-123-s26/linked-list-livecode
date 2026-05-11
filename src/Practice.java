public class Practice {
    public static void main(String[] args) {
        ListNode myNode = new ListNode();
        myNode.data = 'x';

        ListNode anotherNode = new ListNode();
        anotherNode.data = 't';

        ListNode moreNode = new ListNode();
        moreNode.data = 'r';

        anotherNode.next = moreNode;

        myNode.next = anotherNode;

        ListNode coolNode = new ListNode();
        coolNode.data = 'w';
        coolNode.next = myNode;

        ListNode extra = moreNode;
        moreNode.data = 'e';

        ListNode hello = new ListNode();
        hello.data = 'x';
        extra.next = hello;

        //System.out.println(extra.data);

        // System.out.println(myNode.data);
        // System.out.println(anotherNode.data);
        //printList(coolNode);

        int xCount = countX (coolNode);
        System.out.println(xCount);
    }

    public static void printList(ListNode head) {
        ListNode current = head;
        // Starting from head
        // print all data in list in order
        // keep track of current, starting at head

        //until end of list
        //      //print out data at current
        //      // move current to the next node
        while(current != null) {
            //print out data at current
            System.out.println(current.data);
            // move current to the next node
            current = current.next;
        }
    }

    public static int countX(ListNode head) {
        int count = 0;

        ListNode current = head;
        while (current != null) {
            if (current.data == 'x') {
                count++;
            }
            current = current.next;
        }
        return count;
    }
}

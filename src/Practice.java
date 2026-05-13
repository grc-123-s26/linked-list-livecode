public class Practice {
    public static void main(String[] args) {
        ListNode myNode = new ListNode();
        myNode.data = 'x';

        ListNode anotherNode = new ListNode();
        anotherNode.data = 't';




        myNode.next = anotherNode;

        ListNode moreNode = new ListNode();
        moreNode.data = 'r';

        anotherNode.next = moreNode;


        ListNode coolNode = new ListNode();
        coolNode.data = 'w';
        coolNode.next = myNode; //held x 

        ListNode extra = moreNode;
        moreNode.data = 'e';

        System.out.println(extra.data);

        // ListNode extra = moreNode;
        // moreNode.data = 'e';


        ListNode hello = new ListNode();
        hello.data = 'x';
        extra.next = hello;
        // printList(coolNode);

        //int XCount = countX(coolNode);
        //System.out.println(xCount);

        ListNode newHead = removeAt(coolNode, 2);
        //System.out.println
        printList(newHead);
    }

        // int xCount = countX(coolNode);
        // System.out.println(xCount);


        //System.out.println(myNode.next.next.data);
        // System.out.println(myNode.data);
        // System.out.println(anotherNode.data);

        public static void printList(ListNode head){
            //starting from head
            
                //My Attempt
            //data.next(); **

            //System.out.println() **


            //print all data in list in order

            

            //until end of list
            //      //print out of data at current
                    //move current to the next node


                    ListNode current = head; 
                    while(current != null) {
                        System.out.println(current.data);

                        current = current.next;

                    }
        

        
    }
    //count how many nodes hold an x
    public static int countX(ListNode head){

        int count = 0;

        ListNode current = head;
        while(current != null){
            if(current.data == 'x'){
                count++;
            }
            current = current.next;
        }
        return count;
    }

        //count.node(x);  M.A



        //remove the node at removeIndex, and return the head of the list
        //example:
        // e -> t -> k -> y 
        //removeIndex 2
        // e -> t -> y 
                public static ListNode removeAt(ListNode head, int removeIndex){

                    if(removeIndex == 0){
                        return head.next;
                    }
                    
                    ListNode current = head;

                    for(int i = 0; i < removeIndex -1 ; i++){
                        
                        current = current.next;

                    }

                    current.next = current.next.next;

                    return head; 


        }

    }

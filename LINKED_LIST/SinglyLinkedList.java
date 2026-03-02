class SinglyLinkedList{
    class Node{
        int data ;
        Node next;
        //creating a constructot 

        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
       Node head = null ;
    //insert at beginning

    public void insertatbeginning (int data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode; 
    }
    //delete at begining 
    public void deleteatBeg(){
        if (head==null){
            System.out.println("list is empty");
            return;
        }
         head = head.next;
    }
    // insert at end 
    public void insertatEnd(){
        if(head == null){
            System.out.println("list is empty");
            return;
        }
        Node newNode = new Node (data);
        Node temp = head;
        while (temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;
    }
    //count no. of nodes 
    public int countNode(){
        Node temp = head;
        int count = 0 ;
        while(temp != null){
            count++;
        }
        return count;
    }
    public void display(){
        Node temp = head;
        while (temp!= null)
            System.out.println(temp.data + "->");
            temp = temp.next;
    }
    public static void main(String[] args) {
        SinglyLinkedList node = new SinglyLinkedList();

        node.insertatbeginning(10);
        node.insertatbeginning(20);
        node.insertatbeginning(30);
        node.insertatbeginning(40);
        node.insertatbeginning(50);
        
        node.display();
    }
    
    }


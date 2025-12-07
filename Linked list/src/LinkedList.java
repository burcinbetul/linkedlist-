public class LinkedList {
    Node tail;
    Node head;
    int size;
    public LinkedList(){
        head = null;
        tail = null;
        size = 0;
    }
    public void add(int data,int index){
        Node newNode = new Node(data,index);
        if(head == null){
            head = newNode;
            tail = newNode;
            size++;
            return;
        }
        if(index <= 0){
            head.next = newNode;
            head = newNode;
            size++;
            return;
        }
        if(index >= size){
            tail.next = newNode;
            tail = newNode;
            size++;
            return;
        }
        Node temp = head;
        int count = 0;
        while (count < (index-1)){
            temp = temp.next;
            count++;
        }
        newNode.next = temp.next;
        temp.next = newNode;
        size++;
    }

    public void remove(int index){
        if(head == null){
            System.out.println("The list is empty");
        }
        else if(index <= 0){
            head = head.next;
            size--;
            if(head == null){
                tail = null;
            }
        }
        else if(index >= size-1){
            Node temp = head;
            while (temp.next != tail){
                temp = temp.next;
            }
            temp.next = null;
            tail = temp;
            size--;
        }
        else{
            Node temp = head;
            int count = 0;
            while (count < index-1){
                temp = temp.next;
                count++;
            }
            temp.next = temp.next.next;
            size--;
        }
    }

    public void print(){
        Node temp = head;
        while (temp != null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}

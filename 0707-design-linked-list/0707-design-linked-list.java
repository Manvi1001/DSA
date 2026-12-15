class MyLinkedList {
     class Node{
            int value;
            Node next;
            Node(int value){
                this.value=value;
                this.next=null;
            }
        }
        int size;
        Node head;

    public MyLinkedList() {
       head=null;
       size=0;
        
    }
    
    public int get(int index) {
        Node temp=head;
        if(index<0||index>=size){
            return -1;
        }
        for(int i=0;i<index;i++){
            temp=temp.next;
        }
        return temp.value;
        
    }
    
    public void addAtHead(int val) {
        
        Node newnode=new Node(val);
        newnode.next=head;
        head=newnode;
        size++;
    }
    
    public void addAtTail(int val) {
        Node newnode=new Node(val);
        
        if(head==null){
            head=newnode;
        }
        else{
            Node temp=head;

        while(temp.next!=null){
            temp=temp.next;

        }
        temp.next=newnode;
        
        }
        size++;
    }
    
    public void addAtIndex(int index, int val) {
        Node temp=head;
        if(index<0){
            index=0;
        }
        if(index>size){
            return ;
        }
        if(index==0){
            addAtHead(val);
            return;
        }

        for(int i=0;i<index-1;i++){
            temp=temp.next;

        }
        Node newnode=new Node(val);
        newnode.next=temp.next;

        temp.next=newnode;
        size++;
    }
    
    public void deleteAtIndex(int index) {
        if(index<0||index>=size){
            return;
        }
        if(index==0){
            head=head.next;
            size--;
            return;
        }
        Node temp=head;
        for(int i=0;i<index-1;i++){
            temp=temp.next;

        }
        temp.next=temp.next.next;
        size--;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */
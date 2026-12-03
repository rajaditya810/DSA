class MyLinkedList {
    ListNode head;
    int size;

    public MyLinkedList() {
        head =null;
        size = 0;
    }
    
    public int get(int index) {
        if(index < 0 || index >= size){
            return -1;
        }
        ListNode temp = head;
        for(int i = 0; i < index;i++){
            temp = temp.next;
        }
        return temp.val;

    }
    
    public void addAtHead(int val) {
        ListNode newNode = new ListNode(val);
        newNode.next = head;
        head = newNode;
        size++;
    }
    
    public void addAtTail(int val) {
        ListNode newNode = new ListNode(val);

        if(head == null){
            head = newNode;
        }else{
            ListNode temp = head;
            while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;
        }
        size++;
    }
    
    public void addAtIndex(int index, int val) {
        ListNode newNode = new ListNode(val);
        ListNode temp = head;

        if (index < 0 || index > size) return;

        if (index == 0) {
        addAtHead(val);                      
        return;
    }

        for(int i =0;i<index-1 && temp != null; i++){
            temp = temp.next;
        }
        if(temp == null){
            return;
        }
        newNode.next = temp.next;
        temp.next = newNode;
        size++;
    }
    
    public void deleteAtIndex(int index) {
        ListNode temp = head;
        if(index<0 || index>= size){
            return;
        }

        if(index == 0){
            head = head.next;
        }else{
            for(int i = 0; i<index-1;i++){
            temp = temp.next;
        }
        temp.next = temp.next.next;
        }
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
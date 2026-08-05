public class ll1 {

    private Node head;
    private Node tail;

    private int size;
    public ll1(){ // constructor
        this.size=0;
    }
    public Node get(int index){
        Node temp=head;
        for(int i=0;i<index;i++){
            temp=temp.next;
        }
        return temp;
    }
    public void insertfirst(int value){
        Node node=new Node(value); 
        node.next=head;
        head=node;

        if(tail==null){
            tail=head;
            
        }
        size+=1; 

    }
    public void insert(int value,int index){
        if(index==0){
            insertfirst(value);
            return;
        }
        if(index==size){
            insertlast(value);
            return;
        }
        Node temp=head;
        for(int i=1;i<index;i++){
            temp=temp.next;
        }
        Node node=new Node(value);
        node.next=temp.next;
        temp.next=node;
        size+=1;

    }
    
    public void deletefirst(){
        head=head.next;
        if(head==null){
            tail=null;
        }
        size-=1;
    }
     public void deletelast(){
        if(size<=1){
            deletefirst();
            return;
        }
        Node secondlast=get(size-2);
        tail=secondlast;
        tail.next=null;
        size-=1;
    
        
    }
    public void delete(int index){
        if(index==0){
            deletefirst();
            return;
        }
        if(index==size-1){
            deletelast();
            return;
        }
        Node prev=get(index-1);
        prev.next=prev.next.next;
        size-=1;
    }
    public Node find(int value){
        Node temp=head;
        while(temp!=null){
            if(temp.value==value){
                return temp;
            }
            temp=temp.next;
        }
        return null;
    }
    public void duplicates(){
        Node temp=head;
        while(temp!=null && temp.next!=null){
            if(temp.value==temp.next.value){
                temp.next=temp.next.next;
            }
            else{
                temp=temp.next;
            }
        }
    }
    public static ll1 merge(ll1 first,ll1 second){

        Node f=first.head;
        Node s=second.head;
        ll1 ans=new ll1();
        while(f!=null && s!=null){
            if(f.value<s.value){
                ans.insertlast(f.value);
                f=f.next;
            }
            else{
                ans.insertlast(s.value);
                s=s.next;
            }
        }
        while(f!=null){
            ans.insertlast(f.value);
            f=f.next;
        }
        while(s!=null){
            ans.insertlast(s.value);
            s=s.next;
        }
        return ans;
    }

    public void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.value+ "-> ");
            temp=temp.next;
        }
    }
    public void insertlast(int value ){
        Node node=new Node(value);
        if(tail==null){
            insertfirst(value);
            return;
        }
        tail.next=node;
        tail=node;
        size+=1;

    }

    private class Node{
        private int value;
        private Node next;
        public Node(int value){
            this.value=value;
        }
      
    }
        public static void main(String[] args) {
            ll1 list=new ll1();
            ll1 first=new ll1();
            ll1 second=new ll1();
            first.insertlast(1);
            first.insertlast(3);
            first.insertlast(5);
            second.insertlast(1);
            second.insertlast(2);
            second.insertlast(9);
            ll1 merged=ll1.merge(first,second);
            merged.display();
            System.out.println();
            list.insertlast(1);
            list.insertlast(1);
            list.insertlast(2);
            list.insertlast(2);
            list.insertlast(3);
            //list.insert(33,2);
            //list.deletefirst();
            //list.deletelast();
            //list.delete(2);
            list.insertlast(3);

            list.display();
            list.duplicates();
            System.out.println();
            list.display();
            
            

        }

    
}

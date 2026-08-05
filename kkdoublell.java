public class kkdoublell {
    private Node head;
    private Node tail;
    private class Node{
        int value;
        Node next;
        Node prev;

        public Node(int value){
            this.value=value;
        }
    }

        public void insertfirst(int value){
            Node node=new Node(value);
            node.next=head;
            if(head!=null){
                head.prev=node;
            }
            head=node;
            if(tail==null){
                tail=head;
            }


        }
        public void insertlast(int value){
            Node node=new Node(value);
            if(tail==null){
                insertfirst(value);
                return;
            }
            tail.next=node;
            node.prev=tail;
            node.next=null;
            tail=node;
        }
        public void insert(int value,int index){
            if(index==0){
                insertfirst(value);
                return;
            }
            
        }
        public void display(){
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.value+" -> ");
                temp=temp.next;
            }
            System.out.println("end");

        }
        public static void main(String[] args) {
            kkdoublell list=new kkdoublell();
            list.insertfirst(5);
            list.insertfirst(10);
            list.insertfirst(15);
            list.insertlast(99);
            list.display();

        }

    }  

    


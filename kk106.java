
public class kk106 {
    public class queue{
        protected int[] data;
        private static final int DEFAULT_SIZE=10;
        protected int end=-1;

        public queue(int size){
            this.data=new int[size];

        }
        public queue(){
            this.data=new int[DEFAULT_SIZE];
        }


        public boolean insert(int item){
            if(isfull()){
                System.out.println("queue is full");
                return false;

            }
            end++;
            data[end]=item;
            return true;


        }
        public boolean isfull(){
            return end==data.length-1;

        }
        public boolean isempty(){
            return end==-1;
        }
        public int remove() throws Exception{
            if(isempty()){
                throw new Exception("queue is empty");

            }
            int removed=data[0];
            for(int i=0;i<end;i++){
                data[i]=data[i+1];

            }
            end--;
            return removed;
        }
        public void display(){
            for(int i=0;i<=end;i++){
                System.out.println(data[i]+" ");
            }
            
        }


        

    }
    public static void main(String[] args) throws Exception {
        kk106 obj =new kk106();

       queue q=obj.new queue(5);
        q.insert(1);
        q.insert(2);
        q.insert(3);
        q.insert(4);
        q.insert(5);
        q.display();
        System.out.println(q.remove());
        System.out.println();
        q.display();
    }
    
}

public class kk105 {
    public class customstack{
        protected int[] data;
        protected int ptr=-1;
        private static final int DEFAULT_SIZE=10;//pure custom stack ka size 10 ho jayega;
        public customstack(){
            this.data=new int[DEFAULT_SIZE];
        }
        public customstack(int size){
            this.data=new int[size];

        }
        public boolean push(int item){
            if(isfull()){
                System.out.println("stack is full");
                return false;
            }
          ptr++;
          data[ptr]=item;
          return true;  
        }
        private boolean isfull(){
            return ptr==data.length-1;
        }
        private boolean isempty(){
            return ptr==-1;

        }
        public int pop() throws Exception{
            if(isempty()){
                throw new Exception("stack is empty");
            }
            int removed=data[ptr];
            ptr--;
            return removed;
            
        }
        public int peek() throws Exception{
            if(isempty()){
                throw new Exception("Cannot peek from an empty stack");
            }
            return data[ptr];
        }
        public boolean insert(int item){
            if(isfull()){
                System.out.println("overflow");
                return false;
            }
            ptr++;
            data[ptr]=item;
            return true;
        }
         public boolean delete() throws Exception{
            if(isempty()){
                throw new Exception("Underflow");
                
                
            }
            int removed=data[0];
            for(int i=0;i<ptr;i++){
                data[i]=data[i+1];
            }
            ptr--;
            return true;
         }
         public void display(){
            for(int i=0;i<=ptr;i++){
                System.out.println(data[i]+ " ");

            }
         }
        
    } 
     public static void main(String[] args) {
           kk105 obj =new kk105();
           customstack stack=obj.new customstack();
            stack.push(10);
            stack.push(20);
            stack.push(30);
            stack.display();
            stack.insert(60);
            stack.display();
            
         }

}
    


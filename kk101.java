public class kk101 {
    public static class CustomArrayList{
        private int[] data;
        //private because it cant be directly changed can only be accessed through get and set
        private static int DEFAULT_SIZE =10;
        private int size=0; // also working as index value;

        public CustomArrayList(){
            this.data=new int[DEFAULT_SIZE];

        }
        public void add(int num){
            if(isFull()){
                resize();
            }
            data[size++]=num;

        }
        private boolean isFull(){
            return size==data.length;

        }
        private void resize(){
            int[] temp=new int[data.length*2];
            //copy the current items into the new Array
            for(int i=0;i<data.length;i++){
                temp[i]=data[i];
            }
            data=temp;  
        }
        public int remove(){
            int removed=data[--size];
            return removed;

        }
        public int get(int index){
            return data[index];

        }
        public int size(){
            return size;
        }
        public void set(int index,int value){
            data[index]=value;
        }

        public static void main(String[] args) {
            CustomArrayList list=new CustomArrayList();
            
            list.add(45);
            list.add(3);
            list.add(5);
            list.add(67);
            list.remove();
            System.out.println(list.get(2));
            list.set(1,6789);
            System.out.println(list.size());
            System.out.println(list);
            

        }

    }
    
}

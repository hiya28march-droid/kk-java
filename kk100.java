public class kk100 {
    public class test{
        interface nestedinterfaces{
            boolean isodd(int num);
        }
    }
    public static class Demo implements test.nestedinterfaces{
        @Override
        public boolean isodd(int num){
            return num%2!=0;
        }
    }
    public static void main(String[] args) {
        Demo obj=new Demo();
        System.out.println(obj.isodd(7));

    }
    
}

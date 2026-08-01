public class kk98 {
    public interface Engine{
        static final int price=78000;
        
        void start();
        void stop();
        void acc();
        
    }
    public interface Brake{
        void brake();
    }
    public interface Media{
        void start();
        void stop();
        
    }
    public static class Car implements Engine,Brake{
        @Override
        public void brake(){
            System.out.println("I brake like a normal car");

        }
        @Override
        public void start(){
            System.out.println("I start like a normal car");

        }
        @Override
        public void stop(){
            System.out.println("I stop like a normal car");
        }
        @Override
        public void acc(){
            System.out.println("I accelerate like a normal car");
        }


        
    }
    public static void main(String[] args) {
        Car car=new Car();
        car.acc();
        car.start();
        car.stop();
        car.brake();

        
    }
}

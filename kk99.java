public class kk99 {
    public  interface Engine{

        void start();
        void stop();
    }
    public static class PetrolEngine implements Engine{
        @Override
        public void start(){
            System.out.println("Petrol Engine started");
        }
        @Override
        public void stop(){
            System.out.println("Petrol Engine stopped");
        }

    }
    public static class ElectricEngine implements Engine{
        @Override
        public void start(){
            System.out.println("Electric Engine started");
        }
        @Override
        public void stop(){
            System.out.println("Electric Engine stopped");
        }

    }

    public static class HybridEngine implements Engine{
        @Override
        public void start(){
            System.out.println("Hybrid Engine started");
        }
        @Override
        public void stop(){
            System.out.println("Hybrid Engine stopped");
        }

    }
    public static void main(String[] args) {
        
        Engine e1=new PetrolEngine();
        Engine e2=new ElectricEngine();
        Engine e3=new HybridEngine();

        e1.start();
        e2.stop();
        e3.start();

        

        
    }
}

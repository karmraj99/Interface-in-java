interface InnerDefaultDemo {
    void Demo1();

    default void Demo2(){
        System.out.println("this is using Default method");
    }
    
    default void Demo3(){
        System.out.println("this is using Default method");
    }
}

class Child implements InnerDefaultDemo{
    public void Demo1(){
        System.out.println("this is without using Default method");
    }

    @Override
    public void Demo3(){
        System.out.println("this is override method");
    }
}

public class DefaultDemo {
    public static void main(String[] args) {
        Child c = new Child();

        c.Demo1();
        c.Demo2();
        c.Demo3();
    }
}

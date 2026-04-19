interface InnerstaticDemo {
    void Demo1();

    static void Demo2(){
        System.out.println("This is using Static method");
    };
    
}

class Child implements InnerstaticDemo{
    public void Demo1(){
        System.out.println("This is without using Static method");
    };
}

public class StaticDemo {
    public static void main(String[] args) {
        Child c = new Child();

        c.Demo1();
        InnerstaticDemo.Demo2();
    }
}

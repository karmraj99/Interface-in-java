interface Animal{
    void sound();
}

class Dog implements Animal{
    public void sound(){
        System.out.print("Barks");
    }
}

public class Interface{
    public static void main(String[] args){
        Dog d = new Dog();

        d.sound();
    }
}
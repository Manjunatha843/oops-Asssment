public class Dog extends Animal {
    public void bark(){
        System.out.println("dogs always barks at night");
    }
    public static void main(String[] args){
        Dog d=new Dog();
        d.eat();
        d.bark();

    }
}

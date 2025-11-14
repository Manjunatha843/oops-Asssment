//1.create a class with attributes name and age.create a object and print the values
public class Person {

    public String name;
    public int age;
    //2.create aclass with method   display() and call it using an object
    public void display(){
        System.out.println("i am display method");
    }
    public static void main(String[] args){
        Person person=new Person();
       System.out.println(person.name="abdul");
       System.out.println(person.age=23);
       person.display();
    }
}

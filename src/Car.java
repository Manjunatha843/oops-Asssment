import java.util.Scanner;

public class Car {
    public String brand;
    public Car(){
        brand="BMW";
    }
    public Car(String userBrand){
        brand=userBrand;
    }
    public void display(){
        System.out.println("the brand of normal car is:"+brand);

    }
    public static void main(String[] args){
        Car car=new Car();
        car.display();
        Scanner sc=new Scanner(System.in);
       System.out.println("take input from the user");
       String usercar=sc.nextLine();
       Car car1=new Car(usercar);
        car1.display();
    }
}


//9th problem
public class MethodOverring {
    public void message(){
        System.out.println("parent class method");
    }
}
class overriding extends MethodOverring{
    public void message(){
        System.out.println("child class method");
    }
    public static void main(String[] args){
        overriding or=new overriding();
        or.message();

    }
}

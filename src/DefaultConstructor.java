public class DefaultConstructor {
    //default constructor printing object created succesfully
    public DefaultConstructor(){
        System.out.println("Object created successfully");
    }
    int a;
    int b;
    //parameterized constructor printing sum
    public DefaultConstructor(int a,int b){
        this.a=a;
        this.b=b;
        System.out.println("sum is"+(a+b));
    }
    public static void main(String[] args){
        DefaultConstructor dc=new DefaultConstructor();
        DefaultConstructor dc1=new DefaultConstructor(10,30);
    }
}

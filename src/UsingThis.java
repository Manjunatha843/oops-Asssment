public class UsingThis {
   //instance variables
    int a;
    int b;

    public UsingThis(int a, int b) {
        this.a = a;
        this.b = b;
    }
    public void sum(){
       // here sum is local variable
        int sum =a+b;
        System.out.println(sum);
    }
    public static void main(String[] args){
        UsingThis use=new UsingThis(10,20);
        use.sum();
       System.out.println();
    }
}

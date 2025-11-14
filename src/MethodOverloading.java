public class MethodOverloading {
    int a,b,c;
    public int add(int a, int b){
        return a+b;
    }
    public int add(int a,int b,int c){
        return a+b+c;
    }
    public static void main(String[] args){
        MethodOverloading mo=new MethodOverloading();
        System.out.println("sum of two num ;"+mo.add(13,34));
        System.out.println("sum of three num ;"+mo.add(13,34,67));

    }
}

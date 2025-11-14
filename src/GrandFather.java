public class GrandFather {
    public void strongest(){
        System.out.println("strongest grandfather");
    }
}
 class Father extends GrandFather{
    public void stronger(){
        System.out.println("stronger father");
    }
}
class son extends Father{
    public void strong(){
        System.out.println("strong son");
    }
    public static void main(String[] args){
        son s=new son();
        s.strong();
        s.stronger();
        s.strongest();
    }
}

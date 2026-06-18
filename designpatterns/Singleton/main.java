
public class main {

    public static void main(String[] args){
        President a= President.getInstance();
        President b= President.getInstance();
        if(a==b){
            System.out.println("Same instance");
        }
    }
    
}

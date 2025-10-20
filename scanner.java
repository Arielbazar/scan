package scanner;
import java.util.*;
public class scanner {
    String name;
    int age;
    public static void main(String[] args) {
        scanner scn = new scanner();
        scn.Hello();
        scn.scan();
        scn.input();
    }
    public void scan(){
        Scanner ner = new Scanner (System.in);
        System.out.print("Please input your name: ");
        name = ner.nextLine();
        System.out.print("please input your age: ");
        age = ner.nextInt();
    }
    public void Hello(){
        System.out.println("<===== Hello and Welcome =====> ");
    }
    public void input(){
        System.out.print("Hello "+ name);
        System.out.println("your are " + age +" years old " );    
        
    }
}
import java.util.*;
public class task1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner (System.in);
        

        System.out.println("Enter your name:");
        String name=scanner.nextLine();
        System.out.println("Enter your age:");
        int age=scanner.nextInt();
        if(age <18){
            System.out.println("Access denied !");
        }else{
            System.out.println("Welcome " + name + ". Your age is: " + age);
        }
    }
    
}

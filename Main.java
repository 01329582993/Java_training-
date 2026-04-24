import java.util.*;

public class Main{
    public static void main(String[] args){
        int number[] ={1,2,3,4,5};
        
        for(int num:number){
            System.out.println("Value: "+ num);
        }
        
        List<String> data =new ArrayList<>();

        data.add("Limassou ");
        data.add("Haman");
        data.add("Bello");

        data.forEach(d->System.out.println("My name is :"  +data));

    }
}
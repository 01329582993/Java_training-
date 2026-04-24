import java.util.*;

public class task3 {
    public static void main(String[] args)    {
        Scanner scan = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();
        int input;
        while((input = scan.nextInt()) !=0){
            list.add(input);
        }
        if(!list.isEmpty()){
        list.sort(Comparator.naturalOrder());
            System.out.println("Max value: "+ Collections.max(list));
            System.out.println("Sorted list: "+ list);
        }
    }
}

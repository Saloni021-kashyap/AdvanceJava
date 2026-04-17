import java .util.*;
import java.util.stream.*;
public class main{
    public static void main(String[]args){
        List<Integer>list = Arrays.asList(1,2,3,4,5,6);
        List<Integer> result = list.stream().filter(x->x%2==0).collect(Collectors.toList());
        System.out.println(result);
    }

}
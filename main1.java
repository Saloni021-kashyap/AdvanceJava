import java .util.*;
import java .util.stream.*;
public class main1{
    public static void main(String[] args) {
        List<Integer>list = Arrays.asList(1,2,4,5,5,6,7);
        List<Integer>result = list.stream().map(x->x*x).collect(Collectors.toList());
        System.out.println(result);

    }
}

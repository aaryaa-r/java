import java.util.*;
public class CollectionsMain {
    public static void main(String[] args)
	{
        ArrayList<String> list = new ArrayList<>();
        list.add("Java"); list.add("OOP");
		
        for (String s : list) System.out.println(s);
		
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Alice"); map.put(2, "Bob");
        map.forEach((k, v) -> System.out.println(k + " => " + v));
    }
}

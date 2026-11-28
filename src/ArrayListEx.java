
import java.util.*;

public class ArrayListEx {
    public static void main(String[] args) {
        List<String> cities = new ArrayList<>();
        cities.add("London");
        cities.add("Paris");
        cities.add("New York");
        cities.add("San Francisco");
        cities.add(2,"Sydney");
        System.out.println(cities);
        System.out.println("Does cities contains Paris? "+cities.contains("Paris"));
        System.out.println(cities.indexOf("Paris"));
        cities.remove("Sydney");
        cities.remove(1);
        System.out.println("Cities after deletion: "+cities);
        System.out.println("Cities using for loop: ");
        for(String city:cities){
            System.out.println(city);
        }


        List<String> moreCities = Arrays.asList("Dubai","Singapore");
        cities.addAll(moreCities);
        System.out.println("After adding more cities: "+cities);


        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        System.out.println(list);
    }
}

package chapter12;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Collections {
    public static void main(String[] args){
        //setDemo();
        mapDemo();


    }

    public static void setDemo(){
        Set<String> fruit=new HashSet();
        fruit.add("Apple");
        fruit.add("Banana");
        fruit.add("Orange");
        fruit.add("Lemon");
        fruit.add("Apple");

        System.out.println(fruit.size());
        System.out.println(fruit);

        var i=fruit.iterator();
       /* while(i.hasNext()){
            System.out.println(i.next());
        }*/

        /*for (String item:fruit){
            System.out.println(item);
        }*/

        fruit.forEach(System.out::println);
        fruit.forEach(x-> System.out.println(x));
    }

    public static void mapDemo(){
        Map<String,Integer> fruitCalories=new HashMap();
        fruitCalories.put("Apple",100);
        fruitCalories.put("Banana",150);
        fruitCalories.put("Orange",120);
        fruitCalories.put("Lemon",130);
        System.out.println(fruitCalories);
        for (var item:fruitCalories.entrySet()){
            System.out.println(item.getKey()+" "+item.getValue());
        }
        fruitCalories.forEach((k,v)-> System.out.println((k+" "+v)));

    }

}

import java.util.HashMap;
public class Hashmap{
  public static void main(String[] args){
    HashMap<String,Double> map=new HashMap<>();
    map.put("Apple", 67.5);
    map.put("Banana", 45.0);  
   
    //map.remove("Apple");
    
    System.out.println(map.size());
    //map.containsKey("Banana");
    //map.containsValue(45.0);
    //System.out.println(map.get("Apple"));
    //System.out.println(map.containValues(45.0));
    //System.out.println(map.containsKey("Banana"));
    for(String key:map.keySet()){ 
      System.out.println(key+" : "+map.get(key));
    }

  }
}
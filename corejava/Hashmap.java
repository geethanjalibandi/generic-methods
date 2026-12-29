package corejava;
import java .util.LinkedHashMap;
import java.util.Map;
public class Hashmap {
  public static void main(String[] args) {
	  LinkedHashMap<Integer,String> students = new LinkedHashMap<>();
       students.put(101,"geetha");
       students.put(102,"anjali");
       students.put(103,"balu");
       students.put(104,"ganesh");
	  
	  Object[] keys = students.keySet().toArray();
	  for(int i=0;i<keys.length;i++) {
		  Integer key=(Integer)keys[i];
		  String values=students.get(key);
		  System.out.println("Id" + key + "Name" + values);
	  }
  }
}
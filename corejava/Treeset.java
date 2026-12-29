package corejava;
import java.util.*;
public class Treeset {
 public static void main(String[] args) {
	 TreeSet <Integer>marks=new TreeSet<>();
	 marks.add(10);
	 marks.add(20);
	 marks.add(30);
	 marks.add(40);
	 marks.add(50);
	 marks.first();
	 System.out.println(marks.first());
	 System.out.println(marks.last());
	 System.out.println(marks.higher(80));
	 System.out.println(marks.lower(10));
 }
}

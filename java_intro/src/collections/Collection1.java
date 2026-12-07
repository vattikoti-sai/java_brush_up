package collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Collection1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Collection c = new ArrayList<>();
		c.add("mango");
		c.add(null);
		c.add(10);
		Collection c2 = new ArrayList<>();
		c2.add("mango");
		c2.add(null);
		c2.add(10);
		c2.add("king");
		c2.add(50);
		// keeping common elements and removing other elements
		c2.retainAll(c);
		// removing elements
		c2.removeAll(c);
		System.out.println(c2);
		
		
		// iterating over collection
		Iterator itr = c.iterator();

        while (itr.hasNext()) {
            Object obj=itr.next();
            System.out.println(obj);
        }

}
}

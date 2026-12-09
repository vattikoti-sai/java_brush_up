package collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class EvenOrOddCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int event_count = 0;
		int odd_count=0;


		Collection c= new ArrayList<>();
		c.add(1);
		c.add(2);
		c.add(3);
		c.add(4);
		c.add(5);
		c.add(6);
		c.add(7);
		c.add(8);
		c.add(9);
		c.add(10);
		Iterator <Integer>itr=c.iterator();
		while(itr.hasNext()) {
			Integer a= itr.next();
			if(a%2==0) {
				event_count++;
			}
			else {
				odd_count++;
			}
		}
		
		
		System.out.println("even count is: "+event_count);
		System.out.println("odd count is : "+odd_count);
		
		

	}

}

package classTest02;

public class PostOffice_2 {
	final static int PRICE = 1000;
	   
	int delivery(Box_2[] arBox) {
		int total = 0;
	    for (int i = 0; i < arBox.length; i++) {
	    	total += arBox[i].kg * PRICE;
	    }    
	    return total;
	}
}

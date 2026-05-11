package CafeSystem;

import java.util.ArrayList;;

public class Order {
	private ArrayList<Item> orders = new ArrayList<>();
	
	public void addItem(Item item) {
		orders.add(item);
	}
	
	public void showOrders() {
		System.out.println("Customer Orders:");

		int total = 0; 
		
		for(Item item: orders) {
			System.out.println(item.getName() + " - ₱" + item.getPrice());	
			
			total += item.getPrice();
		}
		
		System.out.println("Total: ₱" + total + "\n");
		
	}
	
	public int calculateTotal() {
		int total = 0;
		
		for(Item item: orders) {
			total += item.getPrice();		
		}
		
		return total;
	}
	
		
}


	
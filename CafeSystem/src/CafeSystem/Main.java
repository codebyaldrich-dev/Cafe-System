	package CafeSystem;
	
	import java.util.Scanner;
	
	public class Main {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			Menu menu = new Menu();
			Order order = new Order();
			UI ui = new UI();
			
			ui.showMainMenu();
			
			System.out.print("Choose your booth: ");
			int boothAnswer = sc.nextInt();
			sc.nextLine();
			
			System.out.print("Enter your username: ");
			String username = sc.nextLine();
			
			System.out.print("Enter your password: ");
			String password = sc.nextLine();
					
			User user = new User(boothAnswer, username, password);
			
			System.out.println();
			
			while(true) {
			
				ui.showServices();
			
				System.out.println();
				System.out.print("Select your service: ");
				int serviceAnswer = sc.nextInt();
				sc.nextLine();
				System.out.println();
				
				switch(serviceAnswer) {
					case 1:
						System.out.println("Selected Booth: " + user.getBoothType() + "\n");
						
						System.out.print("Enter amount of hours: ");
						int hours = sc.nextInt();
						
						user.addSession(hours);
						
						int cost = user.calculateCost();
						sc.nextLine();
						
						System.out.println("Cost: " + cost + "\n");
						
						user.addCost(cost);
					
						break;
					case 2:
						while(true) {
							
							menu.showMenu();
							
							System.out.print("Select your order (0 to finish): ");
							int foodAnswer = sc.nextInt();
							System.out.println();
							
							if(foodAnswer == 0) {
								break;
							}
							
							if(foodAnswer < 1 || foodAnswer > menu.getItems().size()) {
								System.out.println("Invalid choice.");
								continue;
							}
							
							Item chosenItem = menu.getItems().get(foodAnswer - 1);
							
							order.addItem(chosenItem);
							
							System.out.println("Added: " + chosenItem.getName());
						}
						
						order.showOrders();
				
					case 3:
						break;
					case 4:
						System.out.println("Total cost: " + user.getTotalCost() + "\n");
						
						while(true) {
							System.out.print("Check out? (Y/N): ");
							String checkOut = sc.nextLine();
							System.out.println();
							
							if(checkOut.equalsIgnoreCase("YES") || checkOut.equalsIgnoreCase("Y")) {
								System.out.println("Thank you! Exiting...");
								return;
								
							}else if(checkOut.equalsIgnoreCase("NO") || checkOut.equalsIgnoreCase("N")) {
								break;
								
							}else {
								System.out.println("(Invalid answer. (Y/N)");
							}	
						}
						break;
						
				}
			}
		}
		
	
	}

package com.fooddelivery.launch;

import java.util.List;
import java.util.Scanner;

import com.fooddelivery.daoimpl.MenuDAOImpl;
import com.fooddelivery.model.Menu;

public class MenuLaunch {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		MenuDAOImpl menuDAO = new MenuDAOImpl();

		while (true) {

			System.out.println("\n========== MENU MODULE ==========");
			System.out.println("1. Add Menu");
			System.out.println("2. Get Menu");
			System.out.println("3. View All Menus");
			System.out.println("4. Update Menu");
			System.out.println("5. Delete Menu");
			System.out.println("6. Exit");

			System.out.print("Enter Choice : ");
			int choice = scanner.nextInt();

			if (choice == 1) {

				Menu menu = new Menu();

				System.out.print("Enter Restaurant ID : ");
				menu.setRestaurantId(scanner.nextInt());

				scanner.nextLine();

				System.out.print("Enter Item Name : ");
				menu.setItemName(scanner.nextLine());

				System.out.print("Enter Description : ");
				menu.setDescription(scanner.nextLine());

				System.out.print("Enter Price : ");
				menu.setPrice(scanner.nextDouble());

				System.out.print("Is Available (true/false) : ");
				menu.setAvailable(scanner.nextBoolean());

				scanner.nextLine();

				System.out.print("Enter Image Path : ");
				menu.setImagePath(scanner.nextLine());

				int result = menuDAO.addMenu(menu);

				if (result > 0)
					System.out.println("Menu Added Successfully");
				else
					System.out.println("Menu Addition Failed");
			}

			else if (choice == 2) {

				System.out.print("Enter Menu ID : ");
				int menuId = scanner.nextInt();

				Menu menu = menuDAO.getMenu(menuId);

				if (menu != null) {

					System.out.println("Menu ID : " + menu.getMenuId());
					System.out.println("Restaurant ID : " + menu.getRestaurantId());
					System.out.println("Item Name : " + menu.getItemName());
					System.out.println("Description : " + menu.getDescription());
					System.out.println("Price : " + menu.getPrice());
					System.out.println("Available : " + menu.isAvailable());
					System.out.println("Image Path : " + menu.getImagePath());

				} else {

					System.out.println("Menu Not Found");
				}
			}

			else if (choice == 3) {

				List<Menu> menus = menuDAO.getAllMenus();

				if (menus.isEmpty()) {

					System.out.println("No Menus Found");

				} else {

					for (Menu menu : menus) {

						System.out.println("--------------------------------");
						System.out.println("Menu ID : " + menu.getMenuId());
						System.out.println("Restaurant ID : " + menu.getRestaurantId());
						System.out.println("Item Name : " + menu.getItemName());
						System.out.println("Description : " + menu.getDescription());
						System.out.println("Price : " + menu.getPrice());
						System.out.println("Available : " + menu.isAvailable());
						System.out.println("Image Path : " + menu.getImagePath());
					}
				}
			}

			else if (choice == 4) {

				System.out.print("Enter Menu ID to Update : ");
				int menuId = scanner.nextInt();

				Menu menu = menuDAO.getMenu(menuId);

				if (menu != null) {

					System.out.print("Enter Restaurant ID : ");
					menu.setRestaurantId(scanner.nextInt());

					scanner.nextLine();

					System.out.print("Enter Item Name : ");
					menu.setItemName(scanner.nextLine());

					System.out.print("Enter Description : ");
					menu.setDescription(scanner.nextLine());

					System.out.print("Enter Price : ");
					menu.setPrice(scanner.nextDouble());

					System.out.print("Is Available (true/false) : ");
					menu.setAvailable(scanner.nextBoolean());

					scanner.nextLine();

					System.out.print("Enter Image Path : ");
					menu.setImagePath(scanner.nextLine());

					int result = menuDAO.updateMenu(menu);

					if (result > 0)
						System.out.println("Menu Updated Successfully");
					else
						System.out.println("Menu Update Failed");

				} else {

					System.out.println("Menu Not Found");
				}
			}

			else if (choice == 5) {

				System.out.print("Enter Menu ID to Delete : ");
				int menuId = scanner.nextInt();

				int result = menuDAO.deleteMenu(menuId);

				if (result > 0)
					System.out.println("Menu Deleted Successfully");
				else
					System.out.println("Menu Deletion Failed");
			}

			else if (choice == 6) {

				System.out.println("Exiting Menu Module...");
				scanner.close();
				break;
			}

			else {

				System.out.println("Invalid Choice");
			}
		}
	}
}
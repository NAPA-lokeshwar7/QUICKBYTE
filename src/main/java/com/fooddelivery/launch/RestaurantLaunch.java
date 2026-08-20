package com.fooddelivery.launch;

import java.util.List;
import java.util.Scanner;

import com.fooddelivery.daoimpl.RestaurantDAOImpl;
import com.fooddelivery.model.Restaurant;

public class RestaurantLaunch {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		RestaurantDAOImpl restaurantDAO = new RestaurantDAOImpl();

		while (true) {

			System.out.println("\n========== RESTAURANT MODULE ==========");
			System.out.println("1. Add Restaurant");
			System.out.println("2. Get Restaurant");
			System.out.println("3. View All Restaurants");
			System.out.println("4. Update Restaurant");
			System.out.println("5. Delete Restaurant");
			System.out.println("6. Exit");

			System.out.print("Enter Choice : ");
			int choice = scanner.nextInt();

			if (choice == 1) {

				Restaurant restaurant = new Restaurant();

				scanner.nextLine();

				System.out.print("Enter Restaurant Name : ");
				restaurant.setName(scanner.nextLine());

				System.out.print("Enter Cuisine Type : ");
				restaurant.setCuisineType(scanner.nextLine());

				System.out.print("Enter Delivery Time : ");
				restaurant.setDeliveryTime(scanner.nextInt());

				scanner.nextLine();

				System.out.print("Enter Address : ");
				restaurant.setAddress(scanner.nextLine());

				System.out.print("Enter Admin User ID : ");
				restaurant.setAdminUserId(scanner.nextInt());

				System.out.print("Enter Rating : ");
				restaurant.setRating(scanner.nextDouble());

				System.out.print("Is Active (true/false) : ");
				restaurant.setActive(scanner.nextBoolean());

				scanner.nextLine();

				System.out.print("Enter Image Path : ");
				restaurant.setImagePath(scanner.nextLine());

				int result = restaurantDAO.addRestaurant(restaurant);

				if (result > 0) {
					System.out.println("Restaurant Added Successfully");
				} else {
					System.out.println("Restaurant Addition Failed");
				}
			}

			else if (choice == 2) {

				System.out.print("Enter Restaurant ID : ");
				int restaurantId = scanner.nextInt();

				Restaurant restaurant = restaurantDAO.getRestaurant(restaurantId);

				if (restaurant != null) {

					System.out.println("\nRestaurant Details");
					System.out.println("Restaurant ID : " + restaurant.getRestaurantId());
					System.out.println("Name : " + restaurant.getName());
					System.out.println("Cuisine Type : " + restaurant.getCuisineType());
					System.out.println("Delivery Time : " + restaurant.getDeliveryTime());
					System.out.println("Address : " + restaurant.getAddress());
					System.out.println("Admin User ID : " + restaurant.getAdminUserId());
					System.out.println("Rating : " + restaurant.getRating());
					System.out.println("Is Active : " + restaurant.isActive());
					System.out.println("Image Path : " + restaurant.getImagePath());

				} else {

					System.out.println("Restaurant Not Found");
				}
			}

			else if (choice == 3) {

				List<Restaurant> restaurants = restaurantDAO.getAllRestaurants();

				if (restaurants.isEmpty()) {

					System.out.println("No Restaurants Found");

				} else {

					for (Restaurant restaurant : restaurants) {

						System.out.println("--------------------------------");
						System.out.println("Restaurant ID : " + restaurant.getRestaurantId());
						System.out.println("Name : " + restaurant.getName());
						System.out.println("Cuisine Type : " + restaurant.getCuisineType());
						System.out.println("Delivery Time : " + restaurant.getDeliveryTime());
						System.out.println("Address : " + restaurant.getAddress());
						System.out.println("Admin User ID : " + restaurant.getAdminUserId());
						System.out.println("Rating : " + restaurant.getRating());
						System.out.println("Is Active : " + restaurant.isActive());
						System.out.println("Image Path : " + restaurant.getImagePath());
					}
				}
			}

			else if (choice == 4) {

				System.out.print("Enter Restaurant ID to Update : ");
				int restaurantId = scanner.nextInt();

				Restaurant restaurant = restaurantDAO.getRestaurant(restaurantId);

				if (restaurant != null) {

					scanner.nextLine();

					System.out.print("Enter New Restaurant Name : ");
					restaurant.setName(scanner.nextLine());

					System.out.print("Enter New Cuisine Type : ");
					restaurant.setCuisineType(scanner.nextLine());

					System.out.print("Enter New Delivery Time : ");
					restaurant.setDeliveryTime(scanner.nextInt());

					scanner.nextLine();

					System.out.print("Enter New Address : ");
					restaurant.setAddress(scanner.nextLine());

					System.out.print("Enter New Admin User ID : ");
					restaurant.setAdminUserId(scanner.nextInt());

					System.out.print("Enter New Rating : ");
					restaurant.setRating(scanner.nextDouble());

					System.out.print("Enter Active Status (true/false) : ");
					restaurant.setActive(scanner.nextBoolean());

					scanner.nextLine();

					System.out.print("Enter New Image Path : ");
					restaurant.setImagePath(scanner.nextLine());

					int result = restaurantDAO.updateRestaurant(restaurant);

					if (result > 0) {
						System.out.println("Restaurant Updated Successfully");
					} else {
						System.out.println("Restaurant Update Failed");
					}

				} else {

					System.out.println("Restaurant Not Found");
				}
			}

			else if (choice == 5) {

				System.out.print("Enter Restaurant ID to Delete : ");
				int restaurantId = scanner.nextInt();

				int result = restaurantDAO.deleteRestaurant(restaurantId);

				if (result > 0) {
					System.out.println("Restaurant Deleted Successfully");
				} else {
					System.out.println("Restaurant Deletion Failed");
				}
			}

			else if (choice == 6) {

				System.out.println("Exiting Restaurant Module...");
				scanner.close();
				break;
			}

			else {

				System.out.println("Invalid Choice");
			}
		}
	}
}
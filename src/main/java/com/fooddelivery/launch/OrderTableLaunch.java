package com.fooddelivery.launch;

import java.sql.Timestamp;
import java.util.List;
import java.util.Scanner;

import com.fooddelivery.daoimpl.OrderTableDAOImpl;
import com.fooddelivery.model.OrderTable;

public class OrderTableLaunch {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		OrderTableDAOImpl orderDAO = new OrderTableDAOImpl();

		while (true) {

			System.out.println("\n========== ORDER MODULE ==========");
			System.out.println("1. Add Order");
			System.out.println("2. Get Order");
			System.out.println("3. View All Orders");
			System.out.println("4. Update Order");
			System.out.println("5. Delete Order");
			System.out.println("6. Exit");

			System.out.print("Enter Choice : ");
			int choice = scanner.nextInt();

			if (choice == 1) {

				OrderTable order = new OrderTable();

				System.out.print("Enter User ID : ");
				order.setUserId(scanner.nextInt());

				System.out.print("Enter Total Amount : ");
				order.setTotalAmount(scanner.nextDouble());

				scanner.nextLine();

				System.out.print("Enter Status : ");
				order.setStatus(scanner.nextLine());

				System.out.print("Enter Payment Method : ");
				order.setPaymentMethod(scanner.nextLine());

				System.out.print("Enter Restaurant ID : ");
				order.setRestaurantId(scanner.nextInt());

				order.setOrderDate(new Timestamp(System.currentTimeMillis()));

				int result = orderDAO.addOrder(order);

				if (result > 0)
					System.out.println("Order Added Successfully");
				else
					System.out.println("Order Addition Failed");
			}

			else if (choice == 2) {

				System.out.print("Enter Order ID : ");
				int orderId = scanner.nextInt();

				OrderTable order = orderDAO.getOrder(orderId);

				if (order != null) {

					System.out.println("Order ID : " + order.getOrderId());
					System.out.println("User ID : " + order.getUserId());
					System.out.println("Order Date : " + order.getOrderDate());
					System.out.println("Total Amount : " + order.getTotalAmount());
					System.out.println("Status : " + order.getStatus());
					System.out.println("Payment Method : " + order.getPaymentMethod());
					System.out.println("Restaurant ID : " + order.getRestaurantId());

				} else {

					System.out.println("Order Not Found");
				}
			}

			else if (choice == 3) {

				List<OrderTable> orders = orderDAO.getAllOrders();

				if (orders.isEmpty()) {

					System.out.println("No Orders Found");

				} else {

					for (OrderTable order : orders) {

						System.out.println("--------------------------------");
						System.out.println("Order ID : " + order.getOrderId());
						System.out.println("User ID : " + order.getUserId());
						System.out.println("Order Date : " + order.getOrderDate());
						System.out.println("Total Amount : " + order.getTotalAmount());
						System.out.println("Status : " + order.getStatus());
						System.out.println("Payment Method : " + order.getPaymentMethod());
						System.out.println("Restaurant ID : " + order.getRestaurantId());
					}
				}
			}

			else if (choice == 4) {

				System.out.print("Enter Order ID to Update : ");
				int orderId = scanner.nextInt();

				OrderTable order = orderDAO.getOrder(orderId);

				if (order != null) {

					System.out.print("Enter User ID : ");
					order.setUserId(scanner.nextInt());

					System.out.print("Enter Total Amount : ");
					order.setTotalAmount(scanner.nextDouble());

					scanner.nextLine();

					System.out.print("Enter Status : ");
					order.setStatus(scanner.nextLine());

					System.out.print("Enter Payment Method : ");
					order.setPaymentMethod(scanner.nextLine());

					System.out.print("Enter Restaurant ID : ");
					order.setRestaurantId(scanner.nextInt());

					int result = orderDAO.updateOrder(order);

					if (result > 0)
						System.out.println("Order Updated Successfully");
					else
						System.out.println("Order Update Failed");

				} else {

					System.out.println("Order Not Found");
				}
			}

			else if (choice == 5) {

				System.out.print("Enter Order ID to Delete : ");
				int orderId = scanner.nextInt();

				int result = orderDAO.deleteOrder(orderId);

				if (result > 0)
					System.out.println("Order Deleted Successfully");
				else
					System.out.println("Order Deletion Failed");
			}

			else if (choice == 6) {

				System.out.println("Exiting Order Module...");
				scanner.close();
				break;
			}

			else {

				System.out.println("Invalid Choice");
			}
		}
	}
}
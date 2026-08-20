package com.fooddelivery.launch;

import java.util.List;
import java.util.Scanner;

import com.fooddelivery.daoimpl.OrderItemDAOImpl;
import com.fooddelivery.model.OrderItem;

public class OrderItemLaunch {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		OrderItemDAOImpl orderItemDAO = new OrderItemDAOImpl();

		while (true) {

			System.out.println("\n========== ORDER ITEM MODULE ==========");
			System.out.println("1. Add Order Item");
			System.out.println("2. Get Order Item");
			System.out.println("3. View All Order Items");
			System.out.println("4. Update Order Item");
			System.out.println("5. Delete Order Item");
			System.out.println("6. Exit");

			System.out.print("Enter Choice : ");
			int choice = scanner.nextInt();

			if (choice == 1) {

				OrderItem orderItem = new OrderItem();

				System.out.print("Enter Order ID : ");
				orderItem.setOrderId(scanner.nextInt());

				System.out.print("Enter Menu ID : ");
				orderItem.setMenuId(scanner.nextInt());

				System.out.print("Enter Quantity : ");
				orderItem.setQuantity(scanner.nextInt());

				System.out.print("Enter Item Total : ");
				orderItem.setItemTotal(scanner.nextDouble());

				int result = orderItemDAO.addOrderItem(orderItem);

				if (result > 0) {
					System.out.println("Order Item Added Successfully");
				} else {
					System.out.println("Order Item Addition Failed");
				}
			}

			else if (choice == 2) {

				System.out.print("Enter Order Item ID : ");
				int orderItemId = scanner.nextInt();

				OrderItem orderItem = orderItemDAO.getOrderItem(orderItemId);

				if (orderItem != null) {

					System.out.println("Order Item ID : " + orderItem.getOrderItemId());
					System.out.println("Order ID : " + orderItem.getOrderId());
					System.out.println("Menu ID : " + orderItem.getMenuId());
					System.out.println("Quantity : " + orderItem.getQuantity());
					System.out.println("Item Total : " + orderItem.getItemTotal());

				} else {

					System.out.println("Order Item Not Found");
				}
			}

			else if (choice == 3) {

				List<OrderItem> orderItems = orderItemDAO.getAllOrderItems();

				if (orderItems.isEmpty()) {

					System.out.println("No Order Items Found");

				} else {

					for (OrderItem orderItem : orderItems) {

						System.out.println("--------------------------------");
						System.out.println("Order Item ID : " + orderItem.getOrderItemId());
						System.out.println("Order ID : " + orderItem.getOrderId());
						System.out.println("Menu ID : " + orderItem.getMenuId());
						System.out.println("Quantity : " + orderItem.getQuantity());
						System.out.println("Item Total : " + orderItem.getItemTotal());
					}
				}
			}

			else if (choice == 4) {

				System.out.print("Enter Order Item ID to Update : ");
				int orderItemId = scanner.nextInt();

				OrderItem orderItem = orderItemDAO.getOrderItem(orderItemId);

				if (orderItem != null) {

					System.out.print("Enter New Order ID : ");
					orderItem.setOrderId(scanner.nextInt());

					System.out.print("Enter New Menu ID : ");
					orderItem.setMenuId(scanner.nextInt());

					System.out.print("Enter New Quantity : ");
					orderItem.setQuantity(scanner.nextInt());

					System.out.print("Enter New Item Total : ");
					orderItem.setItemTotal(scanner.nextDouble());

					int result = orderItemDAO.updateOrderItem(orderItem);

					if (result > 0) {
						System.out.println("Order Item Updated Successfully");
					} else {
						System.out.println("Order Item Update Failed");
					}

				} else {

					System.out.println("Order Item Not Found");
				}
			}

			else if (choice == 5) {

				System.out.print("Enter Order Item ID to Delete : ");
				int orderItemId = scanner.nextInt();

				int result = orderItemDAO.deleteOrderItem(orderItemId);

				if (result > 0) {
					System.out.println("Order Item Deleted Successfully");
				} else {
					System.out.println("Order Item Deletion Failed");
				}
			}

			else if (choice == 6) {

				System.out.println("Exiting Order Item Module...");
				scanner.close();
				break;
			}

			else {

				System.out.println("Invalid Choice");
			}
		}
	}
}
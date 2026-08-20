package com.fooddelivery.launch;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

import com.fooddelivery.daoimpl.UserDAOImpl;
import com.fooddelivery.model.User;

public class UserLaunch {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		UserDAOImpl userDAO = new UserDAOImpl();

		while (true) {

			System.out.println("\n========== USER MODULE ==========");
			System.out.println("1. Add User");
			System.out.println("2. Get User");
			System.out.println("3. View All Users");
			System.out.println("4. Update User");
			System.out.println("5. Delete User");
			System.out.println("6. Exit");

			System.out.print("Enter Choice : ");
			int choice = scanner.nextInt();

			if (choice == 1) {

				User user = new User();

				scanner.nextLine();

				System.out.print("Enter Username : ");
				user.setUserName(scanner.nextLine());

				System.out.print("Enter Password : ");
				user.setPassword(scanner.nextLine());

				System.out.print("Enter Email : ");
				user.setEmail(scanner.nextLine());

				System.out.print("Enter Address : ");
				user.setAddress(scanner.nextLine());

				System.out.print("Enter Role : ");
				user.setRole(scanner.nextLine());

				Date today = new Date(System.currentTimeMillis());

				user.setCreatedDate(today);
				user.setLoginDate(today);

				int result = userDAO.addUser(user);

				if (result > 0) {
					System.out.println("User Added Successfully");
				} else {
					System.out.println("User Addition Failed");
				}
			}

			else if (choice == 2) {

				System.out.print("Enter User ID : ");
				int userId = scanner.nextInt();

				User user = userDAO.getUser(userId);

				if (user != null) {

					System.out.println("\nUser Details");
					System.out.println("User ID      : " + user.getUserId());
					System.out.println("Username     : " + user.getUserName());
					System.out.println("Password     : " + user.getPassword());
					System.out.println("Email        : " + user.getEmail());
					System.out.println("Address      : " + user.getAddress());
					System.out.println("Role         : " + user.getRole());
					System.out.println("Created Date : " + user.getCreatedDate());
					System.out.println("Login Date   : " + user.getLoginDate());

				} else {

					System.out.println("User Not Found");
				}
			}

			else if (choice == 3) {

				List<User> users = userDAO.getAllUsers();

				if (users.isEmpty()) {

					System.out.println("No Users Found");

				} else {

					for (User user : users) {

						System.out.println("--------------------------------");
						System.out.println("User ID      : " + user.getUserId());
						System.out.println("Username     : " + user.getUserName());
						System.out.println("Password     : " + user.getPassword());
						System.out.println("Email        : " + user.getEmail());
						System.out.println("Address      : " + user.getAddress());
						System.out.println("Role         : " + user.getRole());
						System.out.println("Created Date : " + user.getCreatedDate());
						System.out.println("Login Date   : " + user.getLoginDate());
					}
				}
			}

			else if (choice == 4) {

				System.out.print("Enter User ID to Update : ");
				int userId = scanner.nextInt();

				User user = userDAO.getUser(userId);

				if (user != null) {

					scanner.nextLine();

					System.out.print("Enter New Username : ");
					user.setUserName(scanner.nextLine());

					System.out.print("Enter New Password : ");
					user.setPassword(scanner.nextLine());

					System.out.print("Enter New Email : ");
					user.setEmail(scanner.nextLine());

					System.out.print("Enter New Address : ");
					user.setAddress(scanner.nextLine());

					System.out.print("Enter New Role : ");
					user.setRole(scanner.nextLine());

					int result = userDAO.updateUser(user);

					if (result > 0) {
						System.out.println("User Updated Successfully");
					} else {
						System.out.println("User Update Failed");
					}

				} else {

					System.out.println("User Not Found");
				}
			}

			else if (choice == 5) {

				System.out.print("Enter User ID to Delete : ");
				int userId = scanner.nextInt();

				int result = userDAO.deleteUser(userId);

				if (result > 0) {
					System.out.println("User Deleted Successfully");
				} else {
					System.out.println("User Deletion Failed");
				}
			}

			else if (choice == 6) {

				System.out.println("Exiting User Module...");
				scanner.close();
				break;
			}

			else {

				System.out.println("Invalid Choice");
			}
		}
	}
}
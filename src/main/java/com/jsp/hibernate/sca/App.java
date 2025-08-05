package com.jsp.hibernate.sca;

import java.util.Scanner;

import com.jsp.hibernate.sca.dao.ShoppingCartDao;

public class App {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		ShoppingCartDao scd = new ShoppingCartDao();
		System.out.println("Enter the choice");
		int choice = scanner.nextInt();

		switch (choice) {
		case 1: {
			scd.saveProduct();
			break;
		}
		case 2: {
			scd.SaveUserWithCart();
			break;
		}
		case 3: {
			scd.addProductToUserCart();
			break;
		}
		case 4: {
			scd.removeProductFromUserCart();
			break;
		}
		case 5: {
			scd.findAllProductInCart();
			break;
		}

		default:
			break;
		}
	}
}

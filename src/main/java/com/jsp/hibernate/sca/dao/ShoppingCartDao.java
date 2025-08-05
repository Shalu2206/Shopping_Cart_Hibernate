package com.jsp.hibernate.sca.dao;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.jsp.hibernate.sca.entity.Cart;
import com.jsp.hibernate.sca.entity.Product;
import com.jsp.hibernate.sca.entity.User;

public class ShoppingCartDao {

	EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql-config");
	Scanner scanner = new Scanner(System.in);

	public void saveProduct() {
		System.out.println("Enter the productID");
		int productId = scanner.nextInt();
		System.out.println("Enter the title");
		String title = scanner.next();
		System.out.println("Enter the brand");
		String brand = scanner.next();
		System.out.println("Enter the price");
		int price = scanner.nextInt();

		Product product = new Product();
		product.setProductId(productId);
		product.setTitle(title);
		product.setBrand(brand);
		product.setPrice(price);

		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();

		em.persist(product);

		et.commit();
		em.close();
	}

	public void SaveUserWithCart() {
		System.out.println("Enter the user Id");
		int userId = scanner.nextInt();
		System.out.println("Enter the User name");
		String name = scanner.next();
		System.out.println("Enter the email");
		String email = scanner.next();
		System.out.println("Enter the location");
		String location = scanner.next();
		System.out.println("Enter the city");
		String city = scanner.next();

		User user = new User();
		user.setUserId(userId);
		user.setUserName(name);
		user.setEmail(email);
		user.setLocation(location);
		user.setCity(city);

		System.out.println("Enter the cart id");
		int cartId = scanner.nextInt();
		Cart cart = new Cart();
		cart.setCartId(cartId);

		// Mapping cart object into user object
		user.setCart(cart);

		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();

		em.persist(user);
		em.persist(cart);

		et.commit();
		em.close();
	}

	public void addProductToUserCart() {

		EntityManager em = emf.createEntityManager();
		System.out.println("Enter the product Id");
		Product product = em.find(Product.class, scanner.nextInt());
		if (product != null) {
			System.out.println("Enter the User Id");
			User user = em.find(User.class, scanner.nextInt());
			if (user != null) {
				Cart cart = user.getCart();
				List<Product> pList = cart.getProduct();
				pList.add(product);

				EntityTransaction et = em.getTransaction();
				et.begin();

				em.merge(cart);

				et.commit();
				em.close();
				System.out.println("Product is added to cart");
			} else {
				System.err.println("User is not found");
			}
		} else {
			System.err.println("Product is not found");
		}
	}

	public void removeProductFromUserCart() {
		EntityManager em = emf.createEntityManager();
		System.out.println("Enter the user Id");
		User user = em.find(User.class, scanner.nextInt());
		if (user != null) {
			Cart cart = user.getCart();
			if (cart != null) {
				List<Product> pList = cart.getProduct();
				for (Product product : pList) {
					System.out.println(product);
				}

				System.out.println("Enter the product Id");
				Product product = em.find(Product.class, scanner.nextInt());
				pList.remove(product);

				EntityTransaction et = em.getTransaction();
				et.begin();

				em.merge(cart);

				et.commit();
				em.close();
			} else {
				System.out.println("Cart is Empty");
			}
		} else {
			System.out.println("User not found");
		}
	}

	public void findAllProductInCart() {
		EntityManager em = emf.createEntityManager();
		System.out.println("Enter the user Id");
		User user = em.find(User.class, scanner.nextInt());
		if (user != null) {
			Cart cart = user.getCart();
			if (cart != null) {
				List<Product> pList = cart.getProduct();
				for (Product product : pList) {
					System.out.println(product);
				}
				em.close();
			} else {
				System.out.println("cart is empty");
			}
		} else {
			System.out.println("User not found");
		}
	}
}

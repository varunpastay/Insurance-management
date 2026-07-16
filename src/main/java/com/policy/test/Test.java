package com.policy.test;

import java.util.List;
import java.util.Scanner;

import com.policy.dao.PolicyDao;
import com.policy.dao.Policy_CategorieDAO;
import com.policy.dao.PurchasesDao;
import com.policy.dao.UserDAO;
import com.policy.daoimpl.PolicyDaoImpl;
import com.policy.daoimpl.Policy_CategorieDAOImpl;
import com.policy.daoimpl.PurchasesDaoImpl;
import com.policy.daoimpl.UserDAOImpl;
import com.policy.dto.Policie;
import com.policy.dto.Policy_Categorie;
import com.policy.dto.Purchase;
import com.policy.dto.User;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		User u = new User();
		UserDAO udao = new UserDAOImpl();

		// 1.addUser
//		System.out.println("enter the full name:");
//		u.setFull_name(sc.next());
//
//		System.out.println("enter the email:");
//		u.setEmail(sc.next());
//
//		System.out.println("enter the password:");
//		u.setPassword(sc.next());
//
//		System.out.println("enter the role (ADMIN/CUSTOMER):");
//		u.setRole(sc.next());
//
//		udao.addUser(u);
//		System.out.println("data added successfully");

		// 2.findById
//		System.out.println("enter the user id");
//		User u1 = udao.findById(sc.nextInt());
//		System.out.println(u1);

		// 3.findAll
//		List<User> res = udao.findAll();
//		for (User u2 : res) {
//			System.out.println(u2);
//		}

		// 4.findByEmailAndPassword
//		System.out.println("enter mail and password");
//		User u1 = udao.findByEmailAndPassword(sc.next(), sc.next());
//		if (u1 != null) {
//			System.out.println("Login Successful");
//			System.out.println(u1);
//		} else {
//			System.out.println("Invalid Mail or Password");
//		}

		// 5.updateUser
//		udao.updateUser(u1);

		// 6.deleteUser
//		udao.deleteUser(sc.nextInt());



		Policy_Categorie c = new Policy_Categorie();
		Policy_CategorieDAO cdao = new Policy_CategorieDAOImpl();

		// 1.addCategory
//		System.out.println("enter the category name:");
//		c.setCategory_name(sc.next());
//
//		System.out.println("enter the description:");
//		c.setDescription(sc.next());
//
//		cdao.addCategory(c);
//		System.out.println("data added successfully");

		// 2.findById
//		System.out.println("enter the category id");
//		Policy_Categorie c1 = cdao.findById(sc.nextInt());
//		System.out.println(c1);

		// 3.findAll
//		List<Policy_Categorie> res = cdao.findAll();
//		for (Policy_Categorie c2 : res) {
//			System.out.println(c2);
//		}

		// 4.updateCategory
//		cdao.updateCategory(c1);

		// 5.deleteCategory
//		cdao.deleteCategory(sc.nextInt());



		Policie p = new Policie();
		PolicyDao pdao = new PolicyDaoImpl();

		// 1.addPolicy
//		System.out.println("enter the category id:");
//		p.setCategory_id(sc.nextInt());
//
//		System.out.println("enter the policy name:");
//		p.setPolicy_name(sc.next());
//
//		System.out.println("enter the premium amount:");
//		p.setPremium_amount(sc.nextDouble());
//
//		System.out.println("enter the coverage amount:");
//		p.setCoveage_amount(sc.nextDouble());
//
//		System.out.println("enter the duration in months:");
//		p.setDuration_months(sc.nextInt());
//
//		System.out.println("enter the description:");
//		p.setDescription(sc.next());
//
//		System.out.println("enter the status (ACTIVE/INACTIVE):");
//		p.setStatus(sc.next());
//
//		pdao.addPolicy(p);
//		System.out.println("data added successfully");

		// 2.findById
//		System.out.println("enter the policy id");
//		Policie p1 = pdao.findById(sc.nextInt());
//		System.out.println(p1);

		// 3.findAll
//		List<Policie> res = pdao.findAll();
//		for (Policie p2 : res) {
//			System.out.println(p2);
//		}

		// 4.findByCategory
//		System.out.println("enter the category id");
//		List<Policie> res = pdao.findByCategory(sc.nextInt());
//		for (Policie p2 : res) {
//			System.out.println(p2);
//		}

		// 5.updatePolicy
//		pdao.updatePolicy(p1);

		// 6.deletePolicy
//		pdao.deletePolicy(sc.nextInt());



		Purchase pu = new Purchase();
		PurchasesDao pudao = new PurchasesDaoImpl();

		// 1.addPurchase
//		System.out.println("enter the user id:");
//		pu.setUser_id(sc.nextInt());
//
//		System.out.println("enter the policy id:");
//		pu.setPolicy_id(sc.nextInt());
//
//		System.out.println("enter the policy number:");
//		pu.setPolicy_number(sc.next());
//
//		System.out.println("enter the purchase amount:");
//		pu.setPurchase_amount(sc.nextDouble());
//
//		System.out.println("enter the payment status (PAID/PENDING/FAILED):");
//		pu.setPayment_status(sc.next());
//
//		System.out.println("enter the status (ACTIVE/EXPIRED/CANCELLED):");
//		pu.setStatus(sc.next());
//
//		System.out.println("enter the duration in months:");
//		pudao.addPurchase(pu, sc.nextInt());
//		System.out.println("data added successfully");

		// 2.findById
//		System.out.println("enter the purchase id");
//		Purchase p1 = pudao.findById(sc.nextInt());
//		System.out.println(p1);

		// 3.findByUser
//		System.out.println("enter the user id");
//		List<Purchase> res = pudao.findByUser(sc.nextInt());
//		for (Purchase p2 : res) {
//			System.out.println(p2);
//		}

		// 4.findAll
//		List<Purchase> res = pudao.findAll();
//		for (Purchase p2 : res) {
//			System.out.println(p2);
//		}

		// 5.updateStatus
//		System.out.println("enter the purchase id:");
//		Integer id = sc.nextInt();
//
//		System.out.println("enter the new status (ACTIVE/EXPIRED/CANCELLED):");
//		String status = sc.next();
//
//		pudao.updateStatus(id, status);

		// 6.deletePurchase
//		System.out.println("enter the id to delete");
//		pudao.deletePurchase(sc.nextInt());

	}

}

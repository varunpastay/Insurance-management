package com.policy.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.policy.dao.PurchasesDao;
import com.policy.dto.Purchase;
import com.policy.utility.Connector;

public class PurchasesDaoImpl implements PurchasesDao {

	private Connection con;

	public PurchasesDaoImpl() {
		this.con = Connector.requestConnection();
	}

	@Override
	public void addPurchase(Purchase p, Integer durationMonths) {
		String query = "INSERT INTO purchases VALUES(0,?,?,?,?,sysdate(),DATE_ADD(sysdate(), INTERVAL ? MONTH),?,?,sysdate())";
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, p.getPolicy_number());
			ps.setInt(2, p.getUser_id());
			ps.setInt(3, p.getPolicy_id());
			ps.setDouble(4, p.getPurchase_amount());
			ps.setInt(5, durationMonths);
			ps.setString(6, p.getPayment_status());
			ps.setString(7, p.getStatus());
			ps.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public Purchase findById(Integer id) {
		// TODO Auto-generated method stub
		String query = "SELECT * FROM purchases WHERE purchase_id=?";
		Purchase p = null;
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				p = new Purchase();
				p.setPurchase_id(rs.getInt("purchase_id"));
				p.setPolicy_number(rs.getString("policy_number"));
				p.setUser_id(rs.getInt("user_id"));
				p.setPolicy_id(rs.getInt("policy_id"));
				p.setPurchase_amount(rs.getDouble("purchase_amount"));
				p.setPurchase_date(rs.getString("purchase_date"));
				p.setExpiry_date(rs.getString("expiry_date"));
				p.setPayment_status(rs.getString("payment_status"));
				p.setStatus(rs.getString("status"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return p;
	}

	@Override
	public List<Purchase> findByUser(Integer userId) {
		// TODO Auto-generated method stub
		String query = "SELECT * FROM purchases WHERE user_id=?";
		Purchase p = null;
		List<Purchase> res = new ArrayList();
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, userId);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				p = new Purchase();
				p.setPurchase_id(rs.getInt("purchase_id"));
				p.setPolicy_number(rs.getString("policy_number"));
				p.setUser_id(rs.getInt("user_id"));
				p.setPolicy_id(rs.getInt("policy_id"));
				p.setPurchase_amount(rs.getDouble("purchase_amount"));
				p.setPurchase_date(rs.getString("purchase_date"));
				p.setExpiry_date(rs.getString("expiry_date"));
				p.setPayment_status(rs.getString("payment_status"));
				p.setStatus(rs.getString("status"));
				res.add(p);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public List<Purchase> findAll() {
		// TODO Auto-generated method stub
		String query = "SELECT * FROM purchases";
		Purchase p = null;
		List<Purchase> res = new ArrayList();
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				p = new Purchase();
				p.setPurchase_id(rs.getInt("purchase_id"));
				p.setPolicy_number(rs.getString("policy_number"));
				p.setUser_id(rs.getInt("user_id"));
				p.setPolicy_id(rs.getInt("policy_id"));
				p.setPurchase_amount(rs.getDouble("purchase_amount"));
				p.setPurchase_date(rs.getString("purchase_date"));
				p.setExpiry_date(rs.getString("expiry_date"));
				p.setPayment_status(rs.getString("payment_status"));
				p.setStatus(rs.getString("status"));
				res.add(p);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public void updateStatus(Integer purchaseId, String status) {
		// TODO Auto-generated method stub
		String query = "UPDATE purchases SET status=? WHERE purchase_id=?";
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, status);
			ps.setInt(2, purchaseId);
			ps.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void deletePurchase(Integer id) {
		// TODO Auto-generated method stub
		String query = "DELETE FROM purchases WHERE purchase_id=?";
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, id);
			int rows = ps.executeUpdate();
			if (rows > 0) {
				System.out.println("data deleted sucessfully");
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}

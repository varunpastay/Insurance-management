package com.policy.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.policy.dao.ClaimsDao;
import com.policy.dto.Claim;
import com.policy.utility.Connector;

public class ClaimsDaoImpl implements ClaimsDao {

	private Connection con;

	public ClaimsDaoImpl() {
		this.con = Connector.requestConnection();
	}

	@Override
	public void addClaim(Claim c) {
		String query = "INSERT INTO claims VALUES(0,?,?,?,?,sysdate(),?,sysdate())";
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, c.getPurchase_id());
			ps.setInt(2, c.getUser_id());
			ps.setDouble(3, c.getClaim_amount());
			ps.setString(4, c.getClaim_reason());
			ps.setString(5, c.getStatus());
			ps.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public Claim findById(Integer id) {
		// TODO Auto-generated method stub
		String query = "SELECT * FROM claims WHERE claim_id=?";
		Claim c = null;
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				c = new Claim();
				c.setClaim_id(rs.getInt("claim_id"));
				c.setPurchase_id(rs.getInt("purchase_id"));
				c.setUser_id(rs.getInt("user_id"));
				c.setClaim_amount(rs.getDouble("claim_amount"));
				c.setClaim_reason(rs.getString("claim_reason"));
				c.setClaim_date(rs.getString("claim_date"));
				c.setStatus(rs.getString("status"));
				c.setCreated_at(rs.getString("created_at"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return c;
	}

	@Override
	public List<Claim> findByUser(Integer userId) {
		// TODO Auto-generated method stub
		String query = "SELECT * FROM claims WHERE user_id=?";
		Claim c = null;
		List<Claim> res = new ArrayList();
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, userId);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				c = new Claim();
				c.setClaim_id(rs.getInt("claim_id"));
				c.setPurchase_id(rs.getInt("purchase_id"));
				c.setUser_id(rs.getInt("user_id"));
				c.setClaim_amount(rs.getDouble("claim_amount"));
				c.setClaim_reason(rs.getString("claim_reason"));
				c.setClaim_date(rs.getString("claim_date"));
				c.setStatus(rs.getString("status"));
				c.setCreated_at(rs.getString("created_at"));
				res.add(c);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public List<Claim> findAll() {
		// TODO Auto-generated method stub
		String query = "SELECT * FROM claims";
		Claim c = null;
		List<Claim> res = new ArrayList();
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				c = new Claim();
				c.setClaim_id(rs.getInt("claim_id"));
				c.setPurchase_id(rs.getInt("purchase_id"));
				c.setUser_id(rs.getInt("user_id"));
				c.setClaim_amount(rs.getDouble("claim_amount"));
				c.setClaim_reason(rs.getString("claim_reason"));
				c.setClaim_date(rs.getString("claim_date"));
				c.setStatus(rs.getString("status"));
				c.setCreated_at(rs.getString("created_at"));
				res.add(c);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public void updateStatus(Integer claimId, String status) {
		// TODO Auto-generated method stub
		String query = "UPDATE claims SET status=? WHERE claim_id=?";
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, status);
			ps.setInt(2, claimId);
			ps.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void deleteClaim(Integer id) {
		// TODO Auto-generated method stub
		String query = "DELETE FROM claims WHERE claim_id=?";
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

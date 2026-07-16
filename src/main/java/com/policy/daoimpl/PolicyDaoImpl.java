package com.policy.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.policy.dao.PolicyDao;
import com.policy.dto.Policie;
import com.policy.utility.Connector;

public class PolicyDaoImpl implements PolicyDao {

	private Connection con;

	public PolicyDaoImpl() {
		this.con = Connector.requestConnection();
	}

	@Override
	public void addPolicy(Policie p) {
		String query = "INSERT INTO policies VALUES(0,?,?,?,?,?,?,?,sysdate(),sysdate())";
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, p.getCategory_id());
			ps.setString(2, p.getPolicy_name());
			ps.setDouble(3, p.getPremium_amount());
			ps.setDouble(4, p.getCoveage_amount());
			ps.setInt(5, p.getDuration_months());
			ps.setString(6, p.getDescription());
			ps.setString(7, p.getStatus());
			ps.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public Policie findById(Integer id) {
		// TODO Auto-generated method stub

		String query = "SELECT * FROM policies WHERE policy_id=?";
		Policie p = null;
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				p = new Policie();
				p.setPolicy_id(rs.getInt("policy_id"));
				p.setCategory_id(rs.getInt("category_id"));
				p.setPolicy_name(rs.getString("policy_name"));
				p.setPremium_amount(rs.getDouble("premium_amount"));
				p.setCoveage_amount(rs.getDouble("coverage_amount"));
				p.setDuration_months(rs.getInt("duration_months"));
				p.setDescription(rs.getString("description"));
				p.setStatus(rs.getString("status"));
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return p;
	}

	@Override
	public List<Policie> findAll() {
		// TODO Auto-generated method stub

		String query = "SELECT * FROM policies";
		Policie p = null;
		List<Policie> res = new ArrayList();

		try {
			PreparedStatement ps = con.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				p = new Policie();
				p.setPolicy_id(rs.getInt("policy_id"));
				p.setCategory_id(rs.getInt("category_id"));
				p.setPolicy_name(rs.getString("policy_name"));
				p.setPremium_amount(rs.getDouble("premium_amount"));
				p.setCoveage_amount(rs.getDouble("coverage_amount"));
				p.setDuration_months(rs.getInt("duration_months"));
				p.setDescription(rs.getString("description"));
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
	public void updatePolicy(Policie p) {
		// TODO Auto-generated method stub
		String query = "UPDATE policies SET category_id=?,policy_name=?,premium_amount=?,coverage_amount=?,duration_months=?,description=?,status=? WHERE policy_id=?";

		try {
			PreparedStatement ps = con.prepareStatement(query);

			ps.setInt(1, p.getCategory_id());
			ps.setString(2, p.getPolicy_name());
			ps.setDouble(3, p.getPremium_amount());
			ps.setDouble(4, p.getCoveage_amount());
			ps.setInt(5, p.getDuration_months());
			ps.setString(6, p.getDescription());
			ps.setString(7, p.getStatus());
			ps.setInt(8, p.getPolicy_id());

			ps.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public void deletePolicy(Integer id) {
		// TODO Auto-generated method stub
		String query = "DELETE FROM policies WHERE policy_id=?";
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

	@Override
	public List<Policie> findByCategory(Integer categoryId) {
		// TODO Auto-generated method stub

		String query = "SELECT * FROM policies WHERE category_id=?";
		Policie p = null;
		List<Policie> res = new ArrayList();
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, categoryId);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				p = new Policie();
				p.setPolicy_id(rs.getInt("policy_id"));
				p.setCategory_id(rs.getInt("category_id"));
				p.setPolicy_name(rs.getString("policy_name"));
				p.setPremium_amount(rs.getDouble("premium_amount"));
				p.setCoveage_amount(rs.getDouble("coverage_amount"));
				p.setDuration_months(rs.getInt("duration_months"));
				p.setDescription(rs.getString("description"));
				p.setStatus(rs.getString("status"));
				res.add(p);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
	}

}

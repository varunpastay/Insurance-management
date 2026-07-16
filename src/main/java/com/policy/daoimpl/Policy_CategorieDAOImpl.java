package com.policy.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.policy.dao.Policy_CategorieDAO;
import com.policy.dto.Policy_Categorie;
import com.policy.utility.Connector;

public class Policy_CategorieDAOImpl implements Policy_CategorieDAO {

	private Connection con;

	public Policy_CategorieDAOImpl() {
		this.con = Connector.requestConnection();
	}

	@Override
	public void addCategory(Policy_Categorie c) {
		String query = "INSERT INTO policy_categories VALUES(0,?,?)";
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, c.getCategory_name());
			ps.setString(2, c.getDescription());
			ps.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public Policy_Categorie findById(Integer id) {
		// TODO Auto-generated method stub
		String query = "SELECT * FROM policy_categories WHERE category_id=?";
		Policy_Categorie c = null;
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				c = new Policy_Categorie();
				c.setCategory_id(rs.getInt("category_id"));
				c.setCategory_name(rs.getString("category_name"));
				c.setDescription(rs.getString("description"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return c;
	}

	@Override
	public List<Policy_Categorie> findAll() {
		// TODO Auto-generated method stub
		String query = "SELECT * FROM policy_categories";
		Policy_Categorie c = null;
		List<Policy_Categorie> res = new ArrayList();
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				c = new Policy_Categorie();
				c.setCategory_id(rs.getInt("category_id"));
				c.setCategory_name(rs.getString("category_name"));
				c.setDescription(rs.getString("description"));
				res.add(c);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public void updateCategory(Policy_Categorie c) {
		// TODO Auto-generated method stub
		String query = "UPDATE policy_categories SET category_name=?,description=? WHERE category_id=?";
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, c.getCategory_name());
			ps.setString(2, c.getDescription());
			ps.setInt(3, c.getCategory_id());
			ps.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void deleteCategory(Integer id) {
		// TODO Auto-generated method stub
		String query = "DELETE FROM policy_categories WHERE category_id=?";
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

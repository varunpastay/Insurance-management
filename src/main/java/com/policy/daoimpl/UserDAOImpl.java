package com.policy.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.policy.dao.UserDAO;
import com.policy.dto.User;
import com.policy.utility.Connector;

public class UserDAOImpl implements UserDAO {

	private Connection con;

	public UserDAOImpl() {
		this.con = Connector.requestConnection();
	}

	@Override
	public void addUser(User u) {
		String query = "INSERT INTO users VALUES(0,?,?,?,?,sysdate())";
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, u.getFull_name());
			ps.setString(2, u.getEmail());
			ps.setString(3, u.getPassword());
			ps.setString(4, u.getRole());
			ps.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public User findById(Integer id) {
		// TODO Auto-generated method stub
		String query = "SELECT * FROM users WHERE user_id=?";
		User u = null;
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				u = new User();
				u.setUser_id(rs.getInt("user_id"));
				u.setFull_name(rs.getString("full_name"));
				u.setEmail(rs.getString("email"));
				u.setPassword(rs.getString("password"));
				u.setRole(rs.getString("role"));
				u.setCreated_at(rs.getString("created_at"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return u;
	}

	@Override
	public List<User> findAll() {
		// TODO Auto-generated method stub
		String query = "SELECT * FROM users";
		User u = null;
		List<User> res = new ArrayList();
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				u = new User();
				u.setUser_id(rs.getInt("user_id"));
				u.setFull_name(rs.getString("full_name"));
				u.setEmail(rs.getString("email"));
				u.setPassword(rs.getString("password"));
				u.setRole(rs.getString("role"));
				u.setCreated_at(rs.getString("created_at"));
				res.add(u);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public User findByEmailAndPassword(String email, String password) {
		// TODO Auto-generated method stub
		String query = "SELECT * FROM users WHERE email=? AND password=?";
		User u = null;
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, email);
			ps.setString(2, password);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				u = new User();
				u.setUser_id(rs.getInt("user_id"));
				u.setFull_name(rs.getString("full_name"));
				u.setEmail(rs.getString("email"));
				u.setPassword(rs.getString("password"));
				u.setRole(rs.getString("role"));
				u.setCreated_at(rs.getString("created_at"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return u;
	}

	@Override
	public void updateUser(User u) {
		// TODO Auto-generated method stub
		String query = "UPDATE users SET full_name=?,email=?,password=?,role=? WHERE user_id=?";
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, u.getFull_name());
			ps.setString(2, u.getEmail());
			ps.setString(3, u.getPassword());
			ps.setString(4, u.getRole());
			ps.setInt(5, u.getUser_id());
			ps.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void deleteUser(Integer id) {
		// TODO Auto-generated method stub
		String query = "DELETE FROM users WHERE user_id=?";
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

package com.policy.dao;

import java.util.List;

import com.policy.dto.User;

public interface UserDAO {

	void addUser(User u);

	User findById(Integer id);

	List<User> findAll();

	User findByEmailAndPassword(String email, String password);

	void updateUser(User u);

	void deleteUser(Integer id);

}

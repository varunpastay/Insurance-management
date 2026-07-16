package com.policy.dao;

import java.util.List;

import com.policy.dto.Policie;

public interface PolicyDao {

	void addPolicy(Policie p);

	Policie findById(Integer id);

	List<Policie> findAll();

	void updatePolicy(Policie p);

	void deletePolicy(Integer id);

	List<Policie> findByCategory(Integer categoryId);

}

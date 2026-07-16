package com.policy.dao;

import java.util.List;

import com.policy.dto.Policy_Categorie;

public interface Policy_CategorieDAO {

	void addCategory(Policy_Categorie c);

	Policy_Categorie findById(Integer id);

	List<Policy_Categorie> findAll();

	void updateCategory(Policy_Categorie c);

	void deleteCategory(Integer id);

}

package com.policy.dao;

import java.util.List;

import com.policy.dto.Purchase;

public interface PurchasesDao {

	void addPurchase(Purchase p, Integer durationMonths);

	Purchase findById(Integer id);

	List<Purchase> findByUser(Integer userId);

	List<Purchase> findAll();

	void updateStatus(Integer purchaseId, String status);

	void deletePurchase(Integer id);

}

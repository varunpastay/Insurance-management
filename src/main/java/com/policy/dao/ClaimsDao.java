package com.policy.dao;

import java.util.List;

import com.policy.dto.Claim;

public interface ClaimsDao {

	void addClaim(Claim c);

	Claim findById(Integer id);

	List<Claim> findByUser(Integer userId);

	List<Claim> findAll();

	void updateStatus(Integer claimId, String status);

	void deleteClaim(Integer id);

}

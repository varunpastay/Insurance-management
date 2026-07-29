package com.policy.dto;

public class Claim {
	private Integer claim_id;
	private Integer purchase_id;
	private Integer user_id;
	private Double claim_amount;
	private String claim_reason;
	private String claim_date;
	private String status;
	private String created_at;

	public Integer getClaim_id() {
		return claim_id;
	}
	public void setClaim_id(Integer claim_id) {
		this.claim_id = claim_id;
	}
	public Integer getPurchase_id() {
		return purchase_id;
	}
	public void setPurchase_id(Integer purchase_id) {
		this.purchase_id = purchase_id;
	}
	public Integer getUser_id() {
		return user_id;
	}
	public void setUser_id(Integer user_id) {
		this.user_id = user_id;
	}
	public Double getClaim_amount() {
		return claim_amount;
	}
	public void setClaim_amount(Double claim_amount) {
		this.claim_amount = claim_amount;
	}
	public String getClaim_reason() {
		return claim_reason;
	}
	public void setClaim_reason(String claim_reason) {
		this.claim_reason = claim_reason;
	}
	public String getClaim_date() {
		return claim_date;
	}
	public void setClaim_date(String claim_date) {
		this.claim_date = claim_date;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getCreated_at() {
		return created_at;
	}
	public void setCreated_at(String created_at) {
		this.created_at = created_at;
	}

	@Override
	public String toString() {
		return "Claim [claim_id=" + claim_id + ", purchase_id=" + purchase_id + ", user_id=" + user_id
				+ ", claim_amount=" + claim_amount + ", claim_reason=" + claim_reason + ", claim_date=" + claim_date
				+ ", status=" + status + ", created_at=" + created_at + "]";
	}

}

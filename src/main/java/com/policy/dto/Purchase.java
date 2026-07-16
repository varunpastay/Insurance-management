package com.policy.dto;

public class Purchase {
	private Integer purchase_id;
	private String policy_number;
	private Integer user_id;
	private Integer policy_id;
	private Double purchase_amount;
	private String purchase_date;
	private String expiry_date;
	private String payment_status;
	private String status;

	public Integer getPurchase_id() {
		return purchase_id;
	}
	public void setPurchase_id(Integer purchase_id) {
		this.purchase_id = purchase_id;
	}
	public String getPolicy_number() {
		return policy_number;
	}
	public void setPolicy_number(String policy_number) {
		this.policy_number = policy_number;
	}
	public Integer getUser_id() {
		return user_id;
	}
	public void setUser_id(Integer user_id) {
		this.user_id = user_id;
	}
	public Integer getPolicy_id() {
		return policy_id;
	}
	public void setPolicy_id(Integer policy_id) {
		this.policy_id = policy_id;
	}
	public Double getPurchase_amount() {
		return purchase_amount;
	}
	public void setPurchase_amount(Double purchase_amount) {
		this.purchase_amount = purchase_amount;
	}
	public String getPurchase_date() {
		return purchase_date;
	}
	public void setPurchase_date(String purchase_date) {
		this.purchase_date = purchase_date;
	}
	public String getExpiry_date() {
		return expiry_date;
	}
	public void setExpiry_date(String expiry_date) {
		this.expiry_date = expiry_date;
	}
	public String getPayment_status() {
		return payment_status;
	}
	public void setPayment_status(String payment_status) {
		this.payment_status = payment_status;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Purchase [purchase_id=" + purchase_id + ", policy_number=" + policy_number + ", user_id=" + user_id
				+ ", policy_id=" + policy_id + ", purchase_amount=" + purchase_amount + ", purchase_date="
				+ purchase_date + ", expiry_date=" + expiry_date + ", payment_status=" + payment_status + ", status="
				+ status + "]";
	}

}

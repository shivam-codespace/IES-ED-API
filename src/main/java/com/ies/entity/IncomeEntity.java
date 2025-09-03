package com.ies.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

import lombok.Data;

@Entity
@Data
public class IncomeEntity {
	
	@Id
	@GeneratedValue
	private Integer incomeId;
	private Double monthlySalaryIncome;
	private Double propertyIncome;
	private Double rentIncome;
	private Integer caseNumber;
	
	@OneToOne
	@JoinColumn(name="caseNo")
	private User user;

	public Integer getIncomeId() {
		return incomeId;
	}

	public void setIncomeId(Integer incomeId) {
		this.incomeId = incomeId;
	}

	public Double getMonthlySalaryIncome() {
		return monthlySalaryIncome;
	}

	public void setMonthlySalaryIncome(Double monthlySalaryIncome) {
		this.monthlySalaryIncome = monthlySalaryIncome;
	}

	public Double getPropertyIncome() {
		return propertyIncome;
	}

	public void setPropertyIncome(Double propertyIncome) {
		this.propertyIncome = propertyIncome;
	}

	public Double getRentIncome() {
		return rentIncome;
	}

	public void setRentIncome(Double rentIncome) {
		this.rentIncome = rentIncome;
	}

	public Integer getCaseNumber() {
		return caseNumber;
	}

	public void setCaseNumber(Integer caseNumber) {
		this.caseNumber = caseNumber;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
	
	

}

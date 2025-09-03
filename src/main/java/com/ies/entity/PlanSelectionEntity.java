package com.ies.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

import lombok.Data;

@Data
@Entity
public class PlanSelectionEntity {
	
	@Id
	@GeneratedValue
	private Integer selectionId;
	private String planName;
	
	@OneToOne
	@JoinColumn(name="caseNo")
	private User caseNo;

	public Integer getSelectionId() {
		return selectionId;
	}

	public void setSelectionId(Integer selectionId) {
		this.selectionId = selectionId;
	}

	public String getPlanName() {
		return planName;
	}

	public void setPlanName(String planName) {
		this.planName = planName;
	}

	public User getCaseNo() {
		return caseNo;
	}

	public void setCaseNo(User caseNo) {
		this.caseNo = caseNo;
	}
	
	
}
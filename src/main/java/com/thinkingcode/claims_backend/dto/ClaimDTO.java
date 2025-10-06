package com.thinkingcode.claims_backend.dto;

import java.time.LocalDate;

public class ClaimDTO {
    private String claim;
    private Long claim_id;
    private String adjusting_office;
    private String claimant;
    private String ssn;
    private String status;
    private LocalDate incident_date;
    private String type;
    private String broker_name;
    private String insured;
    private String insurer;
    private String examiner;
    private String supervisor;
    private String accepted;
    private String denied;
    private LocalDate closed;
    private String employee;
    private String jurisdiction;
    private String jurisdiction_claim_number;
    private String body_part;
    private String org1;
    private String org2;
    private LocalDate add_date;
	public String getClaim() {
		return claim;
	}
	public void setClaim(String claim) {
		this.claim = claim;
	}
	public Long getClaim_id() {
		return claim_id;
	}
	public void setClaim_id(Long claim_id) {
		this.claim_id = claim_id;
	}
	public String getAdjusting_office() {
		return adjusting_office;
	}
	public void setAdjusting_office(String adjusting_office) {
		this.adjusting_office = adjusting_office;
	}
	public String getClaimant() {
		return claimant;
	}
	public void setClaimant(String claimant) {
		this.claimant = claimant;
	}
	public String getSsn() {
		return ssn;
	}
	public void setSsn(String ssn) {
		this.ssn = ssn;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public LocalDate getIncident_date() {
		return incident_date;
	}
	public void setIncident_date(LocalDate incident_date) {
		this.incident_date = incident_date;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getBroker_name() {
		return broker_name;
	}
	public void setBroker_name(String broker_name) {
		this.broker_name = broker_name;
	}
	public String getInsured() {
		return insured;
	}
	public void setInsured(String insured) {
		this.insured = insured;
	}
	public String getInsurer() {
		return insurer;
	}
	public void setInsurer(String insurer) {
		this.insurer = insurer;
	}
	public String getExaminer() {
		return examiner;
	}
	public void setExaminer(String examiner) {
		this.examiner = examiner;
	}
	public String getSupervisor() {
		return supervisor;
	}
	public void setSupervisor(String supervisor) {
		this.supervisor = supervisor;
	}
	public String getAccepted() {
		return accepted;
	}
	public void setAccepted(String accepted) {
		this.accepted = accepted;
	}
	public String getDenied() {
		return denied;
	}
	public void setDenied(String denied) {
		this.denied = denied;
	}
	public LocalDate getClosed() {
		return closed;
	}
	public void setClosed(LocalDate closed) {
		this.closed = closed;
	}
	public String getEmployee() {
		return employee;
	}
	public void setEmployee(String employee) {
		this.employee = employee;
	}
	public String getJurisdiction() {
		return jurisdiction;
	}
	public void setJurisdiction(String jurisdiction) {
		this.jurisdiction = jurisdiction;
	}
	public String getJurisdiction_claim_number() {
		return jurisdiction_claim_number;
	}
	public void setJurisdiction_claim_number(String jurisdiction_claim_number) {
		this.jurisdiction_claim_number = jurisdiction_claim_number;
	}
	public String getBody_part() {
		return body_part;
	}
	public void setBody_part(String body_part) {
		this.body_part = body_part;
	}
	public String getOrg1() {
		return org1;
	}
	public void setOrg1(String org1) {
		this.org1 = org1;
	}
	public String getOrg2() {
		return org2;
	}
	public void setOrg2(String org2) {
		this.org2= org2;
	}
	public LocalDate getAdd_date() {
		return add_date;
	}
	public void setAdd_date(LocalDate add_date) {
		this.add_date = add_date;
	}

    // 👉 Generate Getters & Setters (or use Lombok if you prefer)
}

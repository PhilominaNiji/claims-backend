package com.thinkingcode.claims_backend.model;


import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "claim")
public class Claim {

   

    /*@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "claim_id")
    private Long claimId;

    @Column(name = "claimant_name")
    private String claimantName;

    @Column(name = "ssn")
    private String ssn;

    @Column(name = "status") // or the correct DB column like "claim_status_code"
    private String status;

    @Column(name = "incident_date")
    private LocalDate incidentDate;

    // Getters and Setters
    public Long getClaimId() { return claimId; }
    public void setClaimId(Long claimId) { this.claimId = claimId; }

    public String getClaimantName() { return claimantName; }
    public void setClaimantName(String claimantName) { this.claimantName = claimantName; }

    public String getSsn() { return ssn; }
    public void setSsn(String ssn) { this.ssn = ssn; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDate getIncidentDate() { return incidentDate; }
    public void setIncidentDate(LocalDate incidentDate) { this.incidentDate = incidentDate; }
}
*/
	@Id
    @Column(name = "claim_id")
    private Long claimId;

    @Column(name = "adjusting_office_code")
    private String adjustingOfficeCode;

    @Column(name = "ssn")
    private String ssn;

    @Column(name = "claim_status_code")
    private String status;   // map status code (can later join with lookup table if needed)

    @Column(name = "incident_date")
    private LocalDate incidentDate;
    @Column(name = "incident_desc")
    private String incidenttype;

    @Column(name = "broker_name")
    private String brokerName;

    @Column(name = "insured")
    private String insured;

    @Column(name = "insurer")
    private String insurer;

    @Column(name = "examiner")
    private String examiner;

    @Column(name = "supervisor")
    private String supervisor;

    @Column(name = "accepted")
    private String accepted;

    @Column(name = "denied")
    private String denied;

    @Column(name = "closed")
    private LocalDate closed;

    @Column(name = "employee")
    private String employee;

    @Column(name = "jurisdiction_code")
    private String jurisdiction;

    @Column(name = "jurisdiction_claim_number")
    private String jurisdictionClaimNumber;

    @Column(name = "org1_code")
    private String org1;

    @Column(name = "org2_code")
    private String org2;

    @Column(name = "add_date")
    private LocalDate addDate;

    // === Getters & Setters ===
    public Long getClaimId() { return claimId; }
    public void setClaimId(Long claimId) { this.claimId = claimId; }

    public String getAdjustingOfficeCode() { return adjustingOfficeCode; }
    public void setAdjustingOfficeCode(String adjustingOfficeCode) { this.adjustingOfficeCode = adjustingOfficeCode; }

    public String getSsn() { return ssn; }
    public void setSsn(String ssn) { this.ssn = ssn; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDate getIncidentDate() { return incidentDate; }
    public void setIncidentDate(LocalDate incidentDate) { this.incidentDate = incidentDate; }
    
    public String getincidenttypee() { return incidenttype; }
    public void setincidenttype(String incidenttype) { this.incidenttype = incidenttype; }

    public String getBrokerName() { return brokerName; }
    public void setBrokerName(String brokerName) { this.brokerName = brokerName; }

    public String getInsured() { return insured; }
    public void setInsured(String insured) { this.insured = insured; }

    public String getInsurer() { return insurer; }
    public void setInsurer(String insurer) { this.insurer = insurer; }

    public String getExaminer() { return examiner; }
    public void setExaminer(String examiner) { this.examiner = examiner; }

    public String getSupervisor() { return supervisor; }
    public void setSupervisor(String supervisor) { this.supervisor = supervisor; }

    public String getAccepted() { return accepted; }
    public void setAccepted(String accepted) { this.accepted = accepted; }

    public String getDenied() { return denied; }
    public void setDenied(String denied) { this.denied = denied; }

    public LocalDate getClosed() { return closed; }
    public void setClosed(LocalDate closed) { this.closed = closed; }

    public String getEmployee() { return employee; }
    public void setEmployee(String employee) { this.employee = employee; }
    
    public String getJurisdiction() { return jurisdiction; }
    public void setJurisdiction(String jurisdiction) { this.jurisdiction = jurisdiction; }

    public String getJurisdictionClaimNumber() { return jurisdictionClaimNumber; }
    public void setJurisdictionClaimNumber(String jurisdictionClaimNumber) { this.jurisdictionClaimNumber = jurisdictionClaimNumber; }

    public String getOrg1() { return org1; }
    public void setOrg1(String org1) { this.org1 = org1; }

    public String getOrg2() { return org2; }
    public void setOrg2(String org2) { this.org2 = org2; }

    public LocalDate getAddDate() { return addDate; }
    public void setAddDate(LocalDate addDate) { this.addDate = addDate; }
}

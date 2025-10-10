package com.thinkingcode.claims_backend.controller;
import com.thinkingcode.claims_backend.service.ClaimService;
import com.thinkingcode.claims_backend.dto.ClaimDTO;
import com.thinkingcode.claims_backend.model.Claim;
import com.thinkingcode.claims_backend.repository.ClaimRepository;
import com.thinkingcode.claims_backend.specification.ClaimSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.time.LocalDate;
import java.util.List;


@RestController
@CrossOrigin(origins = "http://localhost:4200") // ← ADD THIS LINE
@RequestMapping("/claims")
public class ClaimController {

    @Autowired
    private ClaimRepository claimRepository;

    /*// Get all claims
    @GetMapping
    public List<Claim> getAllClaims() {
        return claimRepository.findAll();
    }
*/
    // Get claim by ID
    @GetMapping("/{id}")
    public Claim getClaimById(@PathVariable Long id) {
        return claimRepository.findById(id).orElse(null);
    }
    @GetMapping("/search")
    public Page<Claim> searchClaims(
            @RequestParam(required = false) String claimantName,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "claimId,asc") String sort
    ) {
        // Sorting
        String[] sortParams = sort.split(",");
        Sort.Direction direction = sortParams[1].equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortParams[0]));

        // Filters
        LocalDate start = startDate != null ? LocalDate.parse(startDate) : null;
        LocalDate end = endDate != null ? LocalDate.parse(endDate) : null;

        Specification<Claim> spec = Specification
                .where(ClaimSpecification.hasClaimantName(claimantName))
                .and(ClaimSpecification.hasStatus(status))
                .and(ClaimSpecification.incidentDateBetween(start, end));

        return claimRepository.findAll(spec, pageable);


    }
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping
    public List<ClaimDTO> getAllClaims() {
        String sql = "SELECT cl.claim_number AS claim, cl.claim_id AS claim_id, " +
                     "ao.adjusting_office_desc AS adjusting_office, " +
                     "ca.claimant_name AS claimant, ca.ssn AS ssn, " +
                     "cs.claimant_status_desc AS status, cl.incident_date AS incident_date, " +
                     "cl.incident_desc AS incidenttype, mp.carrier_client AS broker_name, " +
                     "ca.entity_name AS insured, uw.underwriter_name AS insurer, " +
                     "ex.examiner_desc AS examiner, ca.supervisor1_code AS supervisor, " +
                     "ca.accepted AS accepted, ca.denied AS denied, cl.claim_closed_date AS closed, " +
                     "ca.employee AS employee, j.jurisdiction_desc AS jurisdiction, " +
                     "cl.jurisdiction_claim_number AS jurisdiction_claim_number, " +
                     "bp.body_part_desc AS body_part, cl.org1_code AS org1, cl.org2_code AS org2, " +
                     "cl.add_date AS add_date " +
                     "FROM claim cl " +
                     "LEFT JOIN claimant ca ON ca.claim_id = cl.claim_id " +
                     "LEFT JOIN adjusting_office ao ON ao.adjusting_office_code = cl.adjusting_office_code " +
                     "LEFT JOIN claimant_status cs ON cs.claimant_status_code = ca.claimant_status_code " +
                     "LEFT JOIN policy_details pd ON pd.policy_details_id = cl.master_policy_id " +
                     "LEFT JOIN master_policy mp ON mp.master_policy_id = cl.master_policy_id " +
                     "LEFT JOIN underwriter uw ON uw.underwriter_id = cl.underwriter_code " +
                     "LEFT JOIN examiner ex ON ex.examiner_code = cl.examiner_code " +
                     "LEFT JOIN jurisdiction j ON j.jurisdiction_code = cl.jurisdiction_code::bigint " +
                     "LEFT JOIN body_part bp ON bp.body_part_code = ca.body_part_code " +
                     "ORDER BY cl.claim_id LIMIT 100";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            ClaimDTO dto = new ClaimDTO();
            dto.setClaim(rs.getString("claim"));
            dto.setClaim_id(rs.getLong("claim_id"));
            dto.setAdjusting_office(rs.getString("adjusting_office"));
            dto.setClaimant(rs.getString("claimant"));
            dto.setSsn(rs.getString("ssn"));
            dto.setStatus(rs.getString("status"));
            dto.setIncident_date(rs.getDate("incident_date") != null ? rs.getDate("incident_date").toLocalDate() : null);
            dto.setincidenttype(rs.getString("incidenttype"));
            dto.setBroker_name(rs.getString("broker_name"));
            dto.setInsured(rs.getString("insured"));
            dto.setInsurer(rs.getString("insurer"));
            dto.setExaminer(rs.getString("examiner"));
            dto.setSupervisor(rs.getString("supervisor"));
            dto.setAccepted(rs.getString("accepted"));
            dto.setDenied(rs.getString("denied"));
            dto.setClosed(rs.getDate("closed") != null ? rs.getDate("closed").toLocalDate() : null);
            dto.setEmployee(rs.getString("employee"));
            dto.setJurisdiction(rs.getString("jurisdiction"));
            dto.setJurisdiction_claim_number(rs.getString("jurisdiction_claim_number"));
            dto.setBody_part(rs.getString("body_part"));
            dto.setOrg1_code(rs.getString("org1"));
            dto.setOrg2_code(rs.getString("org2"));
            dto.setAdd_date(rs.getDate("add_date") != null ? rs.getDate("add_date").toLocalDate() : null);
            return dto;
        });
    }
	/*
	 * @Autowired private ClaimService claimService;
	 * 
	 * @GetMapping("/search") public List<ClaimDTO> searchClaims(
	 * 
	 * @RequestParam(required = false) String claimNumber,
	 * 
	 * @RequestParam(required = false) String claimant,
	 * 
	 * @RequestParam(required = false) String ssn,
	 * 
	 * @RequestParam(required = false) String status,
	 * 
	 * @RequestParam(required = false) String employeeNumber // Add more filters if
	 * needed ) { return claimService.searchClaims(claimNumber, claimant, ssn,
	 * status, employeeNumber); }
	 */

}

      



  


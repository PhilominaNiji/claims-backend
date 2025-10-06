package com.thinkingcode.claims_backend.repository;

import com.thinkingcode.claims_backend.model.Claim;

import java.util.List;
import com.thinkingcode.claims_backend.dto.ClaimDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ClaimRepository extends JpaRepository<Claim, Long>, JpaSpecificationExecutor<Claim> {
	/*
	 * @Query("SELECT c FROM Claim c WHERE " +
	 * "(:claimId IS NULL OR c.claimId = :claimId) AND " +
	 * "(:claimant IS NULL OR c.claimant LIKE %:claimant%) AND " +
	 * "(:ssn IS NULL OR c.ssn = :ssn) AND " +
	 * "(:status IS NULL OR c.status = :status) AND " +
	 * "(:employee IS NULL OR c.employee = :employee)") List<ClaimDTO>
	 * findByFilters(@Param("claimId") String claimNumber,
	 * 
	 * @Param("claimant") String claimant,
	 * 
	 * @Param("ssn") String ssn,
	 * 
	 * @Param("status") String status,
	 * 
	 * @Param("employee") String employee);
	 */
}

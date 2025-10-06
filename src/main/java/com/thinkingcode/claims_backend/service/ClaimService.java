package com.thinkingcode.claims_backend.service;

//package com.thinkingcode.claims_backend.service;
import java.util.List;
import com.thinkingcode.claims_backend.dto.ClaimDTO;

import com.thinkingcode.claims_backend.model.Claim;
import com.thinkingcode.claims_backend.repository.ClaimRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ClaimService {

 @Autowired
 private ClaimRepository claimRepository;

 public Page<Claim> getClaims(int page, int size, String sortBy, String direction) {
     Sort sort = direction.equalsIgnoreCase("desc")
             ? Sort.by(sortBy).descending()
             : Sort.by(sortBy).ascending();
     Pageable pageable = PageRequest.of(page, size, sort);
     return claimRepository.findAll(pageable);
 }

 public Optional<Claim> getClaimById(Long id) {
     return claimRepository.findById(id);
 }
	/*
	 * public List<ClaimDTO> searchClaims(String claimNumber, String claimant,
	 * String ssn, String status, String employeeNumber) { // Build your query
	 * dynamically based on which params are non-null // Example using JPA
	 * CriteriaBuilder or QueryDSL // Or just simple repository method return
	 * claimRepository.findByFilters(claimNumber, claimant, ssn, status,
	 * employeeNumber); }
	 */

}

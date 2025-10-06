package com.thinkingcode.claims_backend.specification;

import com.thinkingcode.claims_backend.model.Claim;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

public class ClaimSpecification {

    public static Specification<Claim> hasClaimantName(String name) {
        return (root, query, cb) ->
                name == null ? null : cb.like(cb.lower(root.get("claimantName")), "%" + name.toLowerCase() + "%");
    }

    public static Specification<Claim> hasStatus(String status) {
        return (root, query, cb) ->
                status == null ? null : cb.equal(root.get("status"), status);
    }

    
    public static Specification<Claim> incidentDateBetween(LocalDate start, LocalDate end) {
        return (root, query, cb) -> {
            if (start != null && end != null) {
                return cb.between(root.get("incidentDate"), start, end);
            } else if (start != null) {
                return cb.greaterThanOrEqualTo(root.get("incidentDate"), start);
            } else if (end != null) {
                return cb.lessThanOrEqualTo(root.get("incidentDate"), end);
            }
            return null;
        };
    }
}

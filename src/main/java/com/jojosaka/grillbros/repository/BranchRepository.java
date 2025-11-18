package com.jojosaka.grillbros.repository;

import com.jojosaka.grillbros.model.Branch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BranchRepository extends JpaRepository<Branch, Long> {
    Optional<Branch> findByBranchName(String branchName);

    Optional<Branch> findByAddress(String address);
}

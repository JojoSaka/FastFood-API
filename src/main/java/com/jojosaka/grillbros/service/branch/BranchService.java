package com.jojosaka.grillbros.service.branch;

import com.jojosaka.grillbros.exception.AlreadyExistsException;
import com.jojosaka.grillbros.exception.ResourceNotFoundException;
import com.jojosaka.grillbros.model.Branch;
import com.jojosaka.grillbros.repository.BranchRepository;
import com.jojosaka.grillbros.request.BranchRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BranchService implements IBranchService{

    private final BranchRepository branchRepository;

    @Override
    public List<Branch> getBranches() {
        return branchRepository.findAll();
    }

    @Override
    public Branch getBranchById(Long id) {
        return branchRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Branch not found"));
    }

    @Override
    public Branch addBranch(BranchRequest request) {
        Optional<Branch> existing = branchRepository.findByBranchName(request.getBranchName());

        if (existing.isPresent()) {
            throw new AlreadyExistsException("Branch already exists");
        }

        return branchRepository.save(createBranch(request));
    }

    private Branch createBranch(BranchRequest request) {
        return new Branch(
                request.getBranchName(),
                request.getAddress(),
                request.getContactNumber(),
                request.getOpeningHours(),
                request.getManagerName()
        );
    }

    @Override
    public Branch updateBranch(Long id, BranchRequest request) {
        Branch branch = getBranchById(id);
        branch.setBranchName(request.getBranchName());
        branch.setAddress(request.getAddress());
        branch.setContactNumber(request.getContactNumber());
        branch.setOpeningHours(request.getOpeningHours());
        branch.setManagerName(request.getManagerName());

        return branchRepository.save(branch);
    }

    @Override
    public void deleteBranch(Long id) {
        Branch branch = branchRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Branch not found"));
        branchRepository.delete(branch);
    }

    @Override
    public Branch getBranchByName(String name) {
        return branchRepository.findByBranchName(name).orElseThrow(() -> new ResourceNotFoundException("Branch not found"));
    }

    @Override
    public Branch getBranchByAddress(String address) {
        return branchRepository.findByAddress(address).orElseThrow(() -> new ResourceNotFoundException("Branch not found"));
    }
}

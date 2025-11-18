package com.jojosaka.grillbros.service.branch;

import com.jojosaka.grillbros.model.Branch;
import com.jojosaka.grillbros.request.BranchRequest;

import java.util.List;

public interface IBranchService{
    List<Branch> getBranches();
    Branch getBranchById(Long id);
    Branch addBranch(BranchRequest request);
    Branch updateBranch(Long id, BranchRequest request);
    void deleteBranch(Long id);
    Branch getBranchByName(String name);
    Branch getBranchByAddress(String address);
}

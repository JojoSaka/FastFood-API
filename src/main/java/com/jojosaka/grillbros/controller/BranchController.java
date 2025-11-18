package com.jojosaka.grillbros.controller;

import com.jojosaka.grillbros.exception.AlreadyExistsException;
import com.jojosaka.grillbros.exception.ResourceNotFoundException;
import com.jojosaka.grillbros.model.Branch;
import com.jojosaka.grillbros.model.FoodItem;
import com.jojosaka.grillbros.request.BranchRequest;
import com.jojosaka.grillbros.service.branch.IBranchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.CONFLICT;
import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/branches")
public class BranchController {

    private final IBranchService branchService;

    @GetMapping("/")
    public ResponseEntity<ApiResponse> getAllBranches() {
        try {
            List<Branch> branches = branchService.getBranches();
            return ResponseEntity.ok(new ApiResponse("foodItems", branches));
        } catch (Exception e) {
            return ResponseEntity.status(INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse("Error", INTERNAL_SERVER_ERROR));
        }
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addBranch(@RequestBody BranchRequest request) {
        try {
            Branch newBranch = branchService.addBranch(request);
            return ResponseEntity.ok(new ApiResponse("foodItems", newBranch));
        } catch (AlreadyExistsException e) {
            return ResponseEntity.status(CONFLICT).body(new ApiResponse(e.getMessage(), null));
        }
    }
}

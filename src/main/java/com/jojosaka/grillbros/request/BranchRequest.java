package com.jojosaka.grillbros.request;

import lombok.Data;

@Data
public class BranchRequest {
    private String branchName;
    private String address;
    private String contactNumber;
    private String openingHours;
    private String managerName;
}

package com.jojosaka.grillbros.request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OptionRequest {
    private String name;
    private BigDecimal extraPrice;
}

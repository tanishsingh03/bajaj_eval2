package com.chitkara.bfhl.dto;

import jakarta.validation.constraints.NotNull;
import java.util.List;

/**
 * Request DTO for the /bfhl endpoint.
 */
public class BfhlRequest {

    @NotNull(message = "data array must not be null")
    private List<String> data;

    public BfhlRequest() {}

    public List<String> getData() {
        return data;
    }

    public void setData(List<String> data) {
        this.data = data;
    }
}

package com.chitkara.bfhl.service;

import com.chitkara.bfhl.dto.BfhlRequest;
import com.chitkara.bfhl.dto.BfhlResponse;

/**
 * Service interface defining the contract for the BFHL processing logic.
 */
public interface BfhlService {

    /**
     * Processes the input data array and produces a categorised response.
     *
     * @param request the incoming request containing the data array
     * @return a populated {@link BfhlResponse}
     */
    BfhlResponse process(BfhlRequest request);
}

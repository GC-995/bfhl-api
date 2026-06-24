package com.ruhaansharma.bfhl.service;

import com.ruhaansharma.bfhl.dto.BfhlRequest;
import com.ruhaansharma.bfhl.dto.BfhlResponse;

public interface BfhlService {
    BfhlResponse process(BfhlRequest request);
}

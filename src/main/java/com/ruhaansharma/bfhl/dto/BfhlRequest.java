package com.ruhaansharma.bfhl.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record BfhlRequest(
        @NotNull
        @JsonProperty("data")
        List<String> data
) {
}

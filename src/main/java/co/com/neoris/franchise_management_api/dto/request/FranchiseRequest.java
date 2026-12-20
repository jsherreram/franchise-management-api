package co.com.neoris.franchise_management_api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record FranchiseRequest(
        @NotBlank(message = "The name of the franchise cannot be blank")
        @Size(max = 100, message = "The name of the franchise cannot exceed 100 characters")
        String name
) {}

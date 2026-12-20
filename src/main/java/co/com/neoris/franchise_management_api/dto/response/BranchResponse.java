package co.com.neoris.franchise_management_api.dto.response;

public record BranchResponse(
        Long id,
        String name,
        FranchiseResponse franchise
) {}

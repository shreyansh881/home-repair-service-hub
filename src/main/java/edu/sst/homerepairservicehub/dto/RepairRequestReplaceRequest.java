package edu.sst.homerepairservicehub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record RepairRequestReplaceRequest(
        @NotBlank(message = "Request title is required")
        String title,

        @NotBlank(message = "Problem description is required")
        String description,

        @NotEmpty(message = "At least one category tag is required")
        List<@NotBlank(message = "Category tag must not be blank") String> categoryTags,

        @NotNull(message = "Customer ID is required")
        Long customerId
) {
}

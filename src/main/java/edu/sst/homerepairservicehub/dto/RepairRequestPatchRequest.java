package edu.sst.homerepairservicehub.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record RepairRequestPatchRequest(
        String title,
        String description,
        List<@NotBlank(message = "Category tag must not be blank") String> categoryTags,
        Long customerId
) {
}

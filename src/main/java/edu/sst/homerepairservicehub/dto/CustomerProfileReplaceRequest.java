package edu.sst.homerepairservicehub.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record CustomerProfileReplaceRequest(
        @NotBlank(message = "Customer name is required")
        String name,

        @NotBlank(message = "Contact email is required")
        @Email(message = "Contact email must be valid")
        String email,

        @NotBlank(message = "Description is required")
        String description,

        @NotEmpty(message = "At least one area tag is required")
        List<@NotBlank(message = "Area tag must not be blank") String> areaTags
) {
}

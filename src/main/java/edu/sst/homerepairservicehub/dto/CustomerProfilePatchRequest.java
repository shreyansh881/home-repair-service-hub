package edu.sst.homerepairservicehub.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record CustomerProfilePatchRequest(
        String name,

        @Email(message = "Contact email must be valid")
        String email,

        String description,

        List<@NotBlank(message = "Area tag must not be blank") String> areaTags
) {
}

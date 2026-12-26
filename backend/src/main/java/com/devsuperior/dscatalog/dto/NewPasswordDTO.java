package com.devsuperior.dscatalog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class NewPasswordDTO {

    @NotBlank(message = "This field is required")
    private String token;

    @NotBlank(message = "This field is required")
    @Size(min = 8, message = "The password must contain at least 8 characters")
    private String password;
}

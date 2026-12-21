package com.devsuperior.dscatalog.dto;

import com.devsuperior.dscatalog.entities.User;
import com.devsuperior.dscatalog.services.validation.UserInsertValid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
@UserInsertValid
public class UserInsertDTO extends UserDTO{

    @NotBlank(message = "Field Required")
    @Size(min = 8, message = "Field must be contain at least 8 characters")
    private String password;

}

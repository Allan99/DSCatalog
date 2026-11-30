package com.devsuperior.dscatalog.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(of = {"authority"})
public class RoleDTO {

    private Long id;
    private String authority;
}

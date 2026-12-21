package com.devsuperior.dscatalog.dto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import com.devsuperior.dscatalog.entities.Role;
import com.devsuperior.dscatalog.entities.User;
import com.devsuperior.dscatalog.services.validation.UserInsertValid;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.GrantedAuthority;

@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(of = {"id"})
public class UserDTO {

	@JsonProperty(index = 1)
	private Long id;
	@JsonProperty(index = 2)
	@NotBlank(message = "Field Required")
	private String name;
	@JsonProperty(index = 3)
	@Email(message = "Must enter a valid email")
	private String email;
	@JsonProperty(index = 4)
	private String phone;
	@JsonProperty(index = 5)
	private LocalDate birthDate;

	@JsonProperty(index = 7)
	@Setter(AccessLevel.NONE)
	private List<RoleDTO> roles = new ArrayList<RoleDTO>();

	@Setter(AccessLevel.NONE)
	@Getter(AccessLevel.NONE)
	private ModelMapper modelMapper = new ModelMapper();

	public UserDTO(Long id, String name,
				   String email, String phone, LocalDate birthDate) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.birthDate = birthDate;
	}

	public UserDTO(User entity) {
		id = entity.getId();
		name = entity.getName();
		email = entity.getEmail();
		phone = entity.getPhone();
		birthDate = entity.getBirthDate();
		this.roles = entity.getRoles()
				.stream()
				.map(r -> new RoleDTO(r))
				.collect(Collectors.toList());
	}
	
	public UserDTO(User entity, List<Role> roles) {
		this(entity);
		this.roles = roles
				.stream()
				.map(r -> modelMapper.map(r, RoleDTO.class))
				.collect(Collectors.toList());
	}
}

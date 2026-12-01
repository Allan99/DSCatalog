package com.devsuperior.dscatalog.dto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import com.devsuperior.dscatalog.entities.User;
import com.devsuperior.dscatalog.services.validation.UserInsertValid;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.GrantedAuthority;

@UserInsertValid
@NoArgsConstructor
public class UserDTO {

	@JsonProperty(index = 1)
	private Long id;
	@JsonProperty(index = 2)
	private String name;
	@JsonProperty(index = 3)
	private String email;
	@JsonProperty(index = 4)
	private String phone;
	@JsonProperty(index = 5)
	private LocalDate birthDate;
	@JsonProperty(index = 6)
	private String password;

	@JsonProperty(index = 7)
	private List<RoleDTO> roles = new ArrayList<RoleDTO>();

	private ModelMapper modelMapper = new ModelMapper();

	public UserDTO(Long id, String name,
				   String email, String phone, LocalDate birthDate,
				   String password) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.birthDate = birthDate;
		this.password = password;
	}
	
	public UserDTO(User entity) {
		id = entity.getId();
		name = entity.getName();
		email = entity.getEmail();
		phone = entity.getPhone();
		birthDate = entity.getBirthDate();
		password = entity.getPassword();
		roles = entity
				.getRoles()
				.stream()
				.map(r -> modelMapper.map(r, RoleDTO.class))
				.collect(Collectors.toList());
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public LocalDate getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(LocalDate birthDate) {
		this.birthDate = birthDate;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		UserDTO other = (UserDTO) obj;
		return Objects.equals(id, other.id);
	}

	public List<RoleDTO> getRoles() {
		return roles;
	}
}

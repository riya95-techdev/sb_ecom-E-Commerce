package com.ecommerce.sb_ecom.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name="addresses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Address {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addressId;
	
	@NotBlank
	@Size(min=5,message="street name must be atleast 5 characters")
	private String street;
	
	@NotBlank
	@Size(min=5,message="street name must be atleast 5 characters")
	private String buildingName;
	
	@NotBlank
	@Size(min=5,message="city name must be atleast 5 characters")
	private String city;
	
	@NotBlank
	@Size(min=2,message="state name must be atleast 2 characters")
	private String state;
	
	@NotBlank
	@Size(min=2,message="country name must be atleast 2 characters")
	private String country;
	
	@NotBlank
	@Size(min=6,message="pincode name must be atleast 6 characters")
	private String pincode;
	
	@ToString.Exclude
	@ManyToMany(mappedBy = "addresses")
	private List<User> users = new ArrayList<User>();

	public Address(Long addressId,
			@NotBlank @Size(min = 5, message = "street name must be atleast 5 characters") String street,
			@NotBlank @Size(min = 5, message = "street name must be atleast 5 characters") String buildingName,
			@NotBlank @Size(min = 5, message = "city name must be atleast 5 characters") String city,
			@NotBlank @Size(min = 2, message = "state name must be atleast 2 characters") String state,
			@NotBlank @Size(min = 2, message = "country name must be atleast 2 characters") String country,
			@NotBlank @Size(min = 6, message = "pincode name must be atleast 6 characters") String pincode) {
		super();
		this.addressId = addressId;
		this.street = street;
		this.buildingName = buildingName;
		this.city = city;
		this.state = state;
		this.country = country;
		this.pincode = pincode;
	}
	
	
}

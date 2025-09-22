package com.org.blog.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Data;

@Data
public class UserDto {
	
	private int Id;
	private String name ;
	private String about;
	private String email;
	private String password; 

}

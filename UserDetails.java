package com.example.demo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class UserDetails {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="USUARIO", nullable=false, length=100 ,unique=true)
	private String usuario;
	
	@Column(name="NOME", nullable=false, length=100)
	private String username;
	
	@Column(name="EMAIL", nullable=false, length=20, unique=true)
	private String email;
	
	@Column(name="SENHA", nullable=false, length=30)
	private String senha;

	
	
}

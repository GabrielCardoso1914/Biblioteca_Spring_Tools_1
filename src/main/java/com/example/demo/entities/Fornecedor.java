package com.example.demo.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Fornecedor {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column
	private String razaoSocial;

	@Column
	private String nomeFantasia;

	@Column
	private String cnpj;

	@Column
	private String endereco;

	@Column
	private String fone;

	@Column
	private String email;

	@Column
	private String inscriçãoEstadual;

	private String secao;

	private Fornecedor() {

	}

	public Fornecedor(Long id, String razaoSocial, String nomeFantasia, String cnpj, String endereco, String fone,
			String email, String inscriçãoEstadual, String secao) {
		super();
		this.id = id;
		this.razaoSocial = razaoSocial;
		this.nomeFantasia = nomeFantasia;
		this.cnpj = cnpj;
		this.endereco = endereco;
		this.fone = fone;
		this.email = email;
		this.inscriçãoEstadual = inscriçãoEstadual;
		this.secao = secao;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getRazaoSocial() {
		return razaoSocial;
	}

	public void setRazaoSocial(String razaoSocial) {
		this.razaoSocial = razaoSocial;
	}

	public String getNomeFantasia() {
		return nomeFantasia;
	}

	public void setNomeFantasia(String nomeFantasia) {
		this.nomeFantasia = nomeFantasia;
	}

	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public String getFone() {
		return fone;
	}

	public void setFone(String fone) {
		this.fone = fone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getInscriçãoEstadual() {
		return inscriçãoEstadual;
	}

	public void setInscriçãoEstadual(String inscriçãoEstadual) {
		this.inscriçãoEstadual = inscriçãoEstadual;
	}

	public String getSecao() {
		return secao;
	}

	public void setSecao(String secao) {
		this.secao = secao;
	}

}

package com.nava.endereco.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.BeanUtils;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "endereco")
public class Endereco {
	
	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	@Column(name = "cep")
	private String cep;
	
	@Column(name = "logradouro")
	private String logradouro;
	
	@Column(name = "complemento")
	private String complemento;
	
	@Column(name = "unidade")
	private String unidade;
	
	@Column(name = "bairro")
	private String bairro;
	
	@Column(name = "localidade")
	private String localidade;
	
	@Column(name = "uf")
	private String uf;
	
	@Column(name = "estado")
	private String estado;
	
	@Column(name = "regiao")
	private String regiao;
	
	@Column(name = "ibge")
	private String ibge;
	
	@Column(name = "gia")
	private String gia;
	
	@Column(name = "ddd")
	private String ddd;
	
	@Column(name = "siafi")
	private String siafi;
	
	@Column(name = "horarioConsulta")
	private String horarioConsulta;
	
	public static Endereco createFromDto(EnderecoDto boletimRequest) {
		Endereco endereco = new Endereco();
        BeanUtils.copyProperties(boletimRequest, endereco);
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        endereco.setHorarioConsulta(LocalDateTime.now().format(formatter));
        
        return endereco;
    }
}

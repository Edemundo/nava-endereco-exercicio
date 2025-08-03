package com.nava.endereco.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nava.endereco.model.EnderecoDto;
import com.nava.endereco.service.EnderecoService;

@RestController
@RequestMapping("/endereco")
public class EnderecoController {
	@Autowired
	private EnderecoService service;

	@GetMapping("/{cep}")
	public ResponseEntity<EnderecoDto> getBuscarPorIdContrato(@PathVariable String cep) {
		return new ResponseEntity<>(service.consultaCep(cep), HttpStatus.OK);
	}

}

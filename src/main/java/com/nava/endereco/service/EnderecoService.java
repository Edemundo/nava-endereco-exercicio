package com.nava.endereco.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nava.endereco.client.ViaCEPClient;
import com.nava.endereco.model.Endereco;
import com.nava.endereco.model.EnderecoDto;
import com.nava.endereco.repository.EnderecoRepository;

@Service
public class EnderecoService {
	
	@Autowired
	private EnderecoRepository enderecoRepository;
	
	@Autowired
	private ViaCEPClient client;

	public EnderecoDto consultaCep(String cep) {
		EnderecoDto enderecoDto = client.getConsultaCep(cep);

		enderecoRepository.save(Endereco.createFromDto(enderecoDto));
		
		return enderecoDto;
	}

}

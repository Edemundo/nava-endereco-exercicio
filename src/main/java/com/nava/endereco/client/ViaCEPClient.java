package com.nava.endereco.client;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nava.endereco.model.EnderecoDto;

@Component
public class ViaCEPClient {
	@Value("${viacep.url}")
	private String host;

	public EnderecoDto getConsultaCep(String cep) {
		EnderecoDto enderecoDto = new EnderecoDto();
		HttpClient client = HttpClient.newHttpClient();

		String url = host.replace("{pathParameter}", cep);

		try {
			HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();

			HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
			HttpStatus status = HttpStatus.resolve(response.statusCode());

			if (status != null && status.is2xxSuccessful()) {
				enderecoDto = new ObjectMapper().readValue(response.body(), EnderecoDto.class);
			} else {
				throw new Exception(response.body());
			}

		} catch (Exception ex) {
			System.err.println("Erro de comunicação com a API: " + ex.getMessage());
		}

		return enderecoDto;
	}
}

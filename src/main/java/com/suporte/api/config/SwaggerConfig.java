package com.suporte.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

	@Bean
	public OpenAPI customOpenApi() {
		return new OpenAPI()
				.info(new Info()
						.title("Api de Suporte Tecnico - Senai")
						.version("1.0.0")
						.description("""
								API REST para gerenciamento de chamados de suporte técnico.

								**Fluxo de status**
								PENDENTE -> EM_ANDAMENTO -> CONCLUIDO
								""")
						.contact(new Contact()
								.name("SENAI Escola Frederico Jacob")
								.email("suporte@senai.br")));
	}
}

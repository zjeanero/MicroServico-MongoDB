package br.com.zjeanero.vendas.online;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.boot.data.mongodb.autoconfigure.DataMongoAutoConfiguration;


@SpringBootApplication
@RefreshScope
@EnableAutoConfiguration(exclude={DataMongoAutoConfiguration.class})
public class ProdutoServiceAlunosApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProdutoServiceAlunosApplication.class, args);
	}

}

package br.com.zjeanero.vendas.online.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;


@Configuration
@EnableMongoRepositories(basePackages = "br.com.zjeanero.vendas.online.repository")
public class MongoConfig {

}

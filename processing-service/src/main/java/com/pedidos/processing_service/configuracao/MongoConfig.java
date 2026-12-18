package com.pedidos.processing_service.configuracao;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.MongoCredential;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MongoConfig {

    @Bean
    public MongoClient mongoClient(
            @Value("${spring.mongodb.uri}") String uri,
            @Value("${MONGODB_USUARIO}") String usuario,
            @Value("${MONGODB_SENHA}") String senha
    ) {

        MongoCredential credencial =
                MongoCredential.createCredential(
                        usuario,
                        "admin",
                        senha.toCharArray()
                );

        MongoClientSettings configuracoes =
                MongoClientSettings.builder()
                        .applyConnectionString(
                                new ConnectionString(uri)
                        )
                        .credential(credencial)
                        .build();

        System.out.println("MongoConfig carregada com sucesso");

        return MongoClients.create(configuracoes);
    }
}
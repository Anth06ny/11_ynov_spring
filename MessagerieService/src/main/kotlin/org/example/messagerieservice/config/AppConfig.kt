package org.example.messagerieservice.config

import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.boot.restclient.autoconfigure.RestClientBuilderConfigurer
import org.springframework.cloud.client.loadbalancer.LoadBalancerInterceptor
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.client.RestClient

@Configuration
class AppConfig {
    @Bean
    @Qualifier("restClient")
    fun restClient(configurer: RestClientBuilderConfigurer): RestClient =
        configurer.configure(RestClient.builder()).build()

    @Bean
    @Qualifier("restClientLB")
    fun restClientLB(configurer: RestClientBuilderConfigurer, lbInterceptor: LoadBalancerInterceptor): RestClient =
        configurer.configure(RestClient.builder())
            .requestInterceptor(lbInterceptor) //Remplace le nom du micro-service par l'adresse d'une instance
            .build()
}
package com.example.hexagonal.config;

import com.example.hexagonal.domain.port.in.ActualizarStockUseCase;
import com.example.hexagonal.domain.port.in.CrearProductoUseCase;
import com.example.hexagonal.domain.port.in.ListarProductosUseCase;
import com.example.hexagonal.domain.port.out.ProductoRepositoryPort;
import com.example.hexagonal.domain.service.ProductoDomainService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public ProductoDomainService productoDomainService(ProductoRepositoryPort repositoryPort) {
        return new ProductoDomainService(repositoryPort);
    }

    @Bean
    public CrearProductoUseCase crearProductoUseCase(ProductoDomainService service) {
        return service;
    }

    @Bean
    public ListarProductosUseCase listarProductosUseCase(ProductoDomainService service) {
        return service;
    }

    @Bean
    public ActualizarStockUseCase actualizarStockUseCase(ProductoDomainService service) {
        return service;
    }
}

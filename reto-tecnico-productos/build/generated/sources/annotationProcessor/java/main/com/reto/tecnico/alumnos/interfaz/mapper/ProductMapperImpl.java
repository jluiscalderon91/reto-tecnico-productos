package com.reto.tecnico.alumnos.interfaz.mapper;

import com.reto.tecnico.alumnos.dominio.model.Product;
import com.reto.tecnico.alumnos.interfaz.dto.ProductRequest;
import com.reto.tecnico.alumnos.interfaz.dto.ProductResponse;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-27T08:43:43-0500",
    comments = "version: 1.5.5.Final, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.5.jar, environment: Java 17.0.10 (Oracle Corporation)"
)
@Component
public class ProductMapperImpl implements ProductMapper {

    @Override
    public Product toEntity(ProductRequest request) {
        if ( request == null ) {
            return null;
        }

        Product.ProductBuilder product = Product.builder();

        product.code( request.getCode() );
        product.name( request.getName() );
        product.description( request.getDescription() );
        product.price( request.getPrice() );
        product.category( request.getCategory() );
        product.state( request.getState() );

        return product.build();
    }

    @Override
    public ProductResponse toResponse(Product product) {
        if ( product == null ) {
            return null;
        }

        ProductResponse.ProductResponseBuilder productResponse = ProductResponse.builder();

        productResponse.id( product.getId() );
        productResponse.code( product.getCode() );
        productResponse.name( product.getName() );
        productResponse.description( product.getDescription() );
        productResponse.price( product.getPrice() );
        productResponse.category( product.getCategory() );
        productResponse.regDate( product.getRegDate() );
        productResponse.modDate( product.getModDate() );
        productResponse.state( product.getState() );

        return productResponse.build();
    }
}

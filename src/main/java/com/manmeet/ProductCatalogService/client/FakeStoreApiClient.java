package com.manmeet.ProductCatalogService.client;


import com.manmeet.ProductCatalogService.dto.FakeStoreProductDto;
import com.manmeet.ProductCatalogService.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RequestCallback;
import org.springframework.web.client.ResponseExtractor;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class FakeStoreApiClient {

    @Autowired
    private RestTemplateBuilder restTemplateBuilder;

    public FakeStoreProductDto getProductById(Long id) {
        ResponseEntity<FakeStoreProductDto> responseEntity =
                requestForEntity(HttpMethod.GET, "https://fakestoreapi.com/products/{id}",
                null, FakeStoreProductDto.class, id);

        if (validateResponse(responseEntity)) {
            return responseEntity.getBody();
        }
        return null;
    }

    public FakeStoreProductDto[] getAllProducts() {
        ResponseEntity<FakeStoreProductDto[]> responseEntity = requestForEntity(HttpMethod.GET, "https://fakestoreapi.com/products",
                null, FakeStoreProductDto[].class);

        if (validateResponse(responseEntity)) {
            return responseEntity.getBody();
        }
        return null;
    }


    public FakeStoreProductDto replaceProduct(long id, FakeStoreProductDto FfakeStoreProductDtoInputProduct) {
        ResponseEntity<FakeStoreProductDto> responseEntity = requestForEntity(HttpMethod.PUT, "https://fakestoreapi.com/products/{id}",
                FfakeStoreProductDtoInputProduct, FakeStoreProductDto.class, id);

        if (validateResponse(responseEntity)) {
            return responseEntity.getBody();
        }
        return null;
    }



    private <T> ResponseEntity<T> requestForEntity(HttpMethod httpMethod , String url, @Nullable Object request, Class<T> responseType, Object... uriVariables) throws RestClientException {
        RestTemplate restTemplate = restTemplateBuilder.build();
        RequestCallback requestCallback = restTemplate.httpEntityCallback(request, responseType);
        ResponseExtractor<ResponseEntity<T>> responseExtractor =
                restTemplate.responseEntityExtractor(responseType);
        return restTemplate.execute(url, httpMethod, requestCallback,
                responseExtractor, uriVariables);
    }

    private Boolean validateResponse(ResponseEntity<?> FakeStoreProductDtoResponseEntity) {
        return FakeStoreProductDtoResponseEntity.hasBody() &&
                FakeStoreProductDtoResponseEntity.getStatusCode().is2xxSuccessful();
    }
}

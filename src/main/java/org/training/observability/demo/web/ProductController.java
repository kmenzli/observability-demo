package org.training.observability.demo.web;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
import org.training.observability.demo.entities.Product;
import org.training.observability.demo.model.Post;
import org.training.observability.demo.repository.ProductRepository;

import java.util.List;

@RestController

public class ProductController {

    private ProductRepository productRepository;
    private RestClient restClient;


    public ProductController(RestClient.Builder restClient, ProductRepository productRepository) {
        this.restClient = restClient.baseUrl("https://jsonplaceholder.typicode.com").build();
        this.productRepository = productRepository;
    }

    @GetMapping("products")
    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    @GetMapping("posts")
    public List<Post> getPosts() {
        return restClient.get()
                .uri("/posts")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Post>>() {
                });
    }

}

package pl.edu.vistula.FirstRestAPI.product.service;

import org.springframework.stereotype.Service;
import pl.edu.vistula.FirstRestAPI.product.api.request.ProductRequest;
import pl.edu.vistula.FirstRestAPI.product.api.request.UpdateProductRequest;
import pl.edu.vistula.FirstRestAPI.product.api.response.ProductResponse;
import pl.edu.vistula.FirstRestAPI.product.domain.Product;
import pl.edu.vistula.FirstRestAPI.product.repostory.ProductRepostory;
import pl.edu.vistula.FirstRestAPI.product.support.ProductMapper;
import pl.edu.vistula.FirstRestAPI.product.support.ProductExceptionSupplier;
import java.util.List;
import java.util.stream.Collectors;
@Service
public class ProductService {

    private final ProductRepostory productRepository;
    private final ProductMapper productMapper;

    public ProductService(ProductRepostory productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    public ProductResponse create(ProductRequest productRequest){
        Product product = productRepository.save(productMapper.toProduct(productRequest));
        return productMapper.toProductResponse(product);

    }
    public ProductResponse update(Long id, UpdateProductRequest updateProductRequest) {
        Product product = productRepository.findById(id).orElseThrow(
                ProductExceptionSupplier.productNotFound(id));

        productRepository.save(productMapper.toProduct(product, updateProductRequest));

        return productMapper.toProductResponse(product);
    }
    public ProductResponse find(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFound(id));

        return productMapper.toProductResponse(product);
    }
    public List<ProductResponse> findAll() {
        return productRepository.findAll().stream()
                .map(productMapper::toProductResponse)
                .collect(Collectors.toList());
    }
    public void delete(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFound(id));
        productRepository.deleteById(product.getId());
    }

}
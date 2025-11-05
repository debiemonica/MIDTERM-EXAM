package product.FinalExam.service;


import product.FinalExam.dto.ProductDTO;
import product.FinalExam.exception.ResourceNotFoundException;
import product.FinalExam.models.Product;
import product.FinalExam.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product findById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product with ID " + id + " not found."));
    }

    public Product save(ProductDTO dto) {
        Product product = new Product();
        product.setName(dto.name());
        product.setDescription(dto.description());
        product.setStock(dto.stock());
        product.setUnit(dto.unit());
        product.setPrice(dto.price());
        return repository.save(product);
    }

    public Product updateProduct(int id, ProductDTO dto) {
        Product product = findById(id);
        product.setName(dto.name());
        product.setDescription(dto.description());
        product.setStock(dto.stock());
        product.setUnit(dto.unit());
        product.setPrice(dto.price());
        return repository.save(product);
    }

    public void deleteProduct(int id) {
        Product product = findById(id);
        repository.delete(product);
    }
}

package ra.edu.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.dto.ProductResponseDTO;
import ra.edu.entity.Product;
import ra.edu.exception.ResourceNotFoundException;
import ra.edu.repository.ProductRepository;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public ProductResponseDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product với ID " + id + " không tồn tại!"));
        return new ProductResponseDTO(product.getId(), product.getName(), product.getSellPrice());
    }
}

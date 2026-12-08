package com.devsuperior.dscatalog.services;

import com.devsuperior.dscatalog.dto.CategoryDTO;
import com.devsuperior.dscatalog.dto.ProductCatalogCardDTO;
import com.devsuperior.dscatalog.dto.ProductDTO;
import com.devsuperior.dscatalog.entities.Category;
import com.devsuperior.dscatalog.entities.Product;
import com.devsuperior.dscatalog.projections.ProductProjection;
import com.devsuperior.dscatalog.repositories.ProductRepository;
import com.devsuperior.dscatalog.services.exceptions.DatabaseException;
import com.devsuperior.dscatalog.services.exceptions.ResourceNotFoundException;
import com.devsuperior.dscatalog.util.Utils;
import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    private ModelMapper modelMapper = new ModelMapper();

    @Transactional(readOnly = true)
    public Page<ProductDTO> findAllPaged(String categoryId, String name, Pageable pageable) {
        List<Long> categoryIds = Arrays.asList();
        if(!"0".equals(categoryId)) {
            String[] vet = categoryId.split(",");
            List<String> list = Arrays.asList(vet);
            categoryIds = list.stream()
                    .map(Long::parseLong).collect(Collectors.toList());
        }
        Page<ProductProjection> projection =
                repository.searchProducts(categoryIds, name, pageable);
        List<Long> productIds = projection.map(ProductProjection::getId).toList();

        List<Product> products = repository.getAllWithCategories(productIds, pageable);
        products = (List<Product>) Utils.replace(projection.getContent(), products);

        List<ProductDTO> productDTOS = products
                .stream()
                .map(p -> new ProductDTO(p, p.getCategories()))
                .toList();

        Page<ProductDTO> productDTOPage = new PageImpl<>(productDTOS,
                projection.getPageable(), projection.getTotalElements());
        return productDTOPage;
    }

    @Transactional(readOnly = true)
    public ProductDTO findById(Long id) {
        Product product = repository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Resource not found."));
        return new ProductDTO(product, product.getCategories());
    }

    @Transactional
    public ProductDTO insert(ProductDTO dto) {
        Product product = new Product();
        copyDtoToEntity(dto, product);
        product = repository.save(product);
        return new ProductDTO(product);
    }

    @Transactional
    public ProductDTO update(Long id, ProductDTO dto) {
        try {
            Product product = repository.getReferenceById(id);
            copyDtoToEntity(dto, product);
            product = repository.save(product);
            return new ProductDTO(product);
        } catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException("Resource not found.");
        }
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Resource not found. Id = " + id);
        }
        try {
            repository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new DatabaseException("Integrity violation.");
        }
    }

    private void copyDtoToEntity(ProductDTO dto, Product product) {
        product.setName(dto.getName());
        product.setImgUrl(dto.getImgUrl());
        product.setPrice(dto.getPrice());
        product.setDescription(dto.getDescription());
        for (CategoryDTO catDTO : dto.getCategories()) {
            Category cat = new Category(catDTO.getId(), catDTO.getName());
            product.getCategories().add(cat);
        }
    }


}

package com.hagag.ecommercejaxrs.service.impl;

import com.hagag.ecommercejaxrs.model.Product;
import com.hagag.ecommercejaxrs.service.ProductService;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

@Stateless
public class ProductServiceImpl implements ProductService {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Product createProduct(Product product) {
        em.persist(product);
        return product;
    }

    @Override
    public List<Product> getAllProducts() {
        return em.createQuery("SELECT p FROM Product p", Product.class).getResultList();
    }

    @Override
    public Product getProductById(Long id) {
        return em.find(Product.class, id);
    }

}

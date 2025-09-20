package com.hagag.ecommercejaxrs.service.impl;

import com.hagag.ecommercejaxrs.dto.OrderRequestDto;
import com.hagag.ecommercejaxrs.model.Order;
import com.hagag.ecommercejaxrs.model.Product;
import com.hagag.ecommercejaxrs.service.OrderService;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

@Stateless
public class OrderServiceImpl implements OrderService {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Order createOrder(OrderRequestDto dto) {
        Product product = em.find(Product.class, dto.getProductId());

        if (product == null) {
            throw new IllegalArgumentException("Product not found");
        }

        Order order = new Order(product, dto.getQuantity());
        em.persist(order);
        return order;
    }

    @Override
    public List<Order> getAllOrders() {
        return em.createQuery("SELECT o FROM Order o", Order.class).getResultList();
    }

    @Override
    public Order getOrderById(Long id) {
        return em.find(Order.class, id);
    }

    @Override
    public List<Order> getOrdersByProductId(Long productId) {
        return em.createQuery("SELECT o FROM Order o WHERE o.product.id = :productId" , Order.class)
                .setParameter("productId", productId).getResultList();
    }

}

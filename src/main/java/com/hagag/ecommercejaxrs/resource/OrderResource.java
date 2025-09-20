package com.hagag.ecommercejaxrs.resource;

import com.hagag.ecommercejaxrs.dto.OrderRequestDto;
import com.hagag.ecommercejaxrs.model.Order;
import com.hagag.ecommercejaxrs.service.OrderService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrderResource {

    @Inject
    private OrderService orderService;

    @POST
    public Order createOrder(OrderRequestDto dto) {
        return orderService.createOrder(dto);
    }

    @GET
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GET
    @Path("/{id}")
    public Order getOrderById(@PathParam("id") Long id) {
        return orderService.getOrderById(id);
    }

    @GET
    @Path("/product/{productId}")
    public List<Order> getOrdersByProduct(@PathParam("productId") Long productId) {
        return orderService.getOrdersByProductId(productId);
    }

}

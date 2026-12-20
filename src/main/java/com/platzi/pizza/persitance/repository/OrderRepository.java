package com.platzi.pizza.persitance.repository;

import com.platzi.pizza.persitance.entity.OrderEntity;
import org.springframework.data.repository.ListCrudRepository;

public interface OrderRepository extends ListCrudRepository<OrderEntity, Integer> {
}

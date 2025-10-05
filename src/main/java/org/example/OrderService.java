package org.example;

import java.util.Optional;

public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public String processOrder(Order order) {
        int result = orderRepository.saveOrder(order);

        return result > 0
                ? "Заказ №" + result + " успешно обработан."
                : "Не удалось обработать заказ.";
    }

    public double calculateTotal(int id) {
        Optional<Order> opt = orderRepository.getOrderById(id);
        return opt.map(Order::getTotalPrice).orElse(0.0);
    }



}

package org.example;

import java.util.Optional;

public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public String processOrder(Order order) {
        if (order == null) {
            return "Ошибка: заказ не может быть null.";
        }

        if (order.getId() <= 0) {
            return "Ошибка: некорректный идентификатор заказа.";
        }

        try {
            int result = orderRepository.saveOrder(order);
            return result > 0
                    ? "Заказ №" + result + " успешно обработан."
                    : "Не удалось обработать заказ.";
        } catch (Exception e) {
            return "Order processing failed";
        }
    }

    public double calculateTotal(int id) {
        Optional<Order> optionalOrder = orderRepository.getOrderById(id);
        if (optionalOrder == null || optionalOrder.isEmpty()) {
            System.out.println("Ошибка: заказ не найден.");
            return 0.0;
        }
        Order order = optionalOrder.get();
        return order.getTotalPrice();
    }
}

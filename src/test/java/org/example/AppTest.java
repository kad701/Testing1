package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import javax.management.Query;
import java.util.Optional;

import static junit.framework.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

/**
 * Unit test for simple App.
 */
public class AppTest {
    private OrderRepository repository;  // мок репозитория
    private OrderService service;        // тестируемый сервис

    private Order createTestOrder(int id, String name, int quantity, double unitPrice) {
        return new Order(id, name, quantity, unitPrice);
    }

    @BeforeEach
    void setUp() {
        repository = mock(OrderRepository.class);
        service = new OrderService(repository);
    }

    @Test
    void testProcessOrderSuccess() {
        // Arrange: создаём заказ и настраиваем мок
        Order order = createTestOrder(1, "Планшет", 5, 700.0);
        when(repository.saveOrder(order)).thenReturn(1);
        // Act: вызываем метод
        String message = service.processOrder(order);
        // Assert: проверяем результат
        assertEquals("Заказ №1 успешно обработан.", message);
        // Verify: убедиться, что метод репозитория вызван ровно один раз
        verify(repository, times(1)).saveOrder(order);
    }

    @Test
    void testProcessOrderNegativeId() {
        Order order = new Order(-1, "Ноутбук", 1, 1200.0);
        String message = service.processOrder(order);
        assertEquals("Ошибка: некорректный идентификатор заказа.", message);
        verify(repository, never()).saveOrder(any());
    }

    @Test
    void testProcessOrderNullOrder() {
        String message = service.processOrder(null);
        assertEquals("Ошибка: заказ не может быть null.", message);
        verify(repository, never()).saveOrder(any());
    }

    @Test
    void testProcessOrderFailure() {
        Order order = createTestOrder(2, "Айфон", 2, 2000.0);
        when(repository.saveOrder(order)).thenReturn(0);
        String message = service.processOrder(order);
        assertEquals("Не удалось обработать заказ.", message);
        verify(repository, times(1)).saveOrder(order);
    }

    @Test
    void testProcessOrderThrowsExceptionHandled() {
        Order order = createTestOrder(3, "Электронная книга", 10, 200.0);
        when(repository.saveOrder(order))
                .thenThrow(new RuntimeException("Ошибка базы данных"));
        String result = service.processOrder(order);
        assertEquals("Order processing failed", result);
        verify(repository, times(1)).saveOrder(order);
    }

    @Test
    void testCalculateTotalSuccess() {
        Order order = createTestOrder(4, "Телевизор", 5, 500.0);
        when(repository.getOrderById(4)).thenReturn(Optional.of(order));
        double total = service.calculateTotal(4);
        assertEquals(2500.0, total, 0.0001);
        verify(repository, times(1)).getOrderById(4);
    }

    @Test
    void testCalculateTotalOrderNotFound() {
        when(repository.getOrderById(5)).thenReturn(Optional.empty());
        double total = service.calculateTotal(5);
        assertEquals(0.0, total, 0.0001);
        verify(repository, times(1)).getOrderById(5);
    }

    @Test
    void testCalculateTotalOrderNotFoundOption2() {
        when(repository.getOrderById(99)).thenReturn(Optional.empty());
        double total = service.calculateTotal(99);
        assertEquals(0.0, total, 0.0001);
        verify(repository, times(1)).getOrderById(99);
    }

    @Test
    void testCalculateTotalWithZeroQuantity() {
        Order order = createTestOrder(6, "Мышь", 0, 25.0);
        when(repository.getOrderById(6)).thenReturn(Optional.of(order));
        double total = service.calculateTotal(6);
        assertEquals(0.0, total, 0.0001);
        verify(repository, times(1)).getOrderById(6);
    }

    @Test
    void testCalculateTotalWithZeroUnitPrice() {
        Order order = createTestOrder(7, "Наушники", 15, 0.0);
        when(repository.getOrderById(7)).thenReturn(Optional.of(order));
        double total = service.calculateTotal(7);
        assertEquals(0.0, total, 0.0001);
        verify(repository, times(1)).getOrderById(7);
    }
}

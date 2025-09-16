package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private PaymentProcessor paymentProcessor;

    @InjectMocks
    OrderService orderService;

    @Test
    void testeRealizarPagamentoAprovado(){
        when(paymentProcessor.processPayment(100)).thenReturn(true);

        boolean pagamentoAprovado = orderService.processOrder(100);

        assertTrue(pagamentoAprovado);

        verify(paymentProcessor, times(1)).processPayment(100);
    }

    @Test
    void testeRealizarPagamentoReprovado(){
        when(paymentProcessor.processPayment(50)).thenReturn(false);

        boolean pagamentoAprovado = orderService.processOrder(50);
        assertFalse(pagamentoAprovado);

        verify(paymentProcessor, times(1)).processPayment(50);
    }

}
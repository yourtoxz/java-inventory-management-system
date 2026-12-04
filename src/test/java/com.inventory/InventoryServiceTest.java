
package com.inventory;

import com.inventory.Exception.DuplicateProductCodeException;
import com.inventory.Model.Product;
import com.inventory.Repository.InventoryRepository;
import com.inventory.Service.InventoryService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.ArgumentCaptor;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class InventoryServiceTest {

    @Mock
    private InventoryRepository inventoryRepository;

    @InjectMocks
    private InventoryService inventoryService;


    //                            BASIC MOCKITO TESTS

    @Test
    void shouldAddProduct() {

        Product product = new Product(
                "Keyboard", 100, new BigDecimal("150.00"), 10
        );

        inventoryService.registerProduct(product);

        verify(inventoryRepository).addProduct(product);
    }

    @Test
    void shouldFindProductByCode() {

        Product product = new Product(
                "Keyboard", 100, new BigDecimal("150.00"), 10
        );

        when(inventoryRepository.findByCode(100)).thenReturn(product);

        Product result = inventoryService.findByCode(100);

        assertEquals(product, result);
        verify(inventoryRepository).findByCode(100);
    }

    @Test
    void shouldReturnNullWhenProductDoesNotExist() {

        Product result = inventoryService.findByCode(999);

        assertNull(result);
        verify(inventoryRepository).findByCode(999);
    }

    @Test
    void shouldPropagateDuplicateProductException() {

        Product product = new Product(
                "Mouse", 100, new BigDecimal("80.00"), 15
        );

        doThrow(DuplicateProductCodeException.class)
                .when(inventoryRepository)
                .addProduct(any(Product.class));

        assertThrows(
                DuplicateProductCodeException.class,
                () -> inventoryService.registerProduct(product)
        );

        verify(inventoryRepository).addProduct(product);
    }

    @Test
    void shouldRemoveProductByCode() {

        inventoryService.removeProduct(100);

        verify(inventoryRepository).removeProduct(100);
    }

    //                            ARGUMENT CAPTOR

    @Test
    void shouldCaptureRegisteredProduct() {

        Product product = new Product(
                "Monitor", 200, new BigDecimal("1200.00"), 5
        );

        inventoryService.registerProduct(product);

        ArgumentCaptor<Product> captor =
                ArgumentCaptor.forClass(Product.class);

        verify(inventoryRepository).addProduct(captor.capture());

        Product capturedProduct = captor.getValue();

        assertEquals(product, capturedProduct);
    }

    @Test
    void shouldCaptureUpdatedQuantity() {

        inventoryService.updateQuantity(200, 999);

        ArgumentCaptor<Integer> codeCaptor =
                ArgumentCaptor.forClass(Integer.class);

        ArgumentCaptor<Integer> quantityCaptor =
                ArgumentCaptor.forClass(Integer.class);

        verify(inventoryRepository).updateQuantity(
                codeCaptor.capture(),
                quantityCaptor.capture()
        );

        Integer capturedCode = codeCaptor.getValue();
        Integer capturedQuantity = quantityCaptor.getValue();

        assertEquals(200, capturedCode);
        assertEquals(999, capturedQuantity);
    }

    //                            INORDER

    @Test
    void shouldVerifyMethodCallOrder() {

        Product product = new Product(
                "Keyboard", 100, new BigDecimal("150.00"), 10
        );

        inventoryService.registerProduct(product);
        inventoryService.updateQuantity(100, 25);

        InOrder inOrder = inOrder(inventoryRepository);

        inOrder.verify(inventoryRepository).addProduct(product);
        inOrder.verify(inventoryRepository).updateQuantity(100, 25);
    }

    //                            TIMES

    @Test
    void shouldVerifyExactNumberOfCalls() {

        inventoryService.removeProduct(100);
        inventoryService.removeProduct(200);
        inventoryService.removeProduct(300);

        verify(inventoryRepository, times(3)).removeProduct(anyInt());
    }

    //                            NEVER

    @Test
    void shouldVerifyMethodWasNeverCalled() {

        inventoryService.findByCode(100);

        verify(inventoryRepository).findByCode(100);
        verify(inventoryRepository, never()).addProduct(any(Product.class));
    }

    //                            ATLEAST

    @Test
    void shouldVerifyAtLeastNumberOfCalls() {

        inventoryService.findByCode(100);
        inventoryService.findByCode(200);
        inventoryService.findByCode(300);

        verify(inventoryRepository, atLeast(2)).findByCode(anyInt());
    }

    //                            ATMOST

    @Test
    void shouldVerifyAtMostNumberOfCalls() {

        inventoryService.findByCode(100);
        inventoryService.findByCode(200);

        verify(inventoryRepository, atMost(3)).findByCode(anyInt());
    }

    //                            VERIFY NO INTERACTIONS

    @Test
    void shouldVerifyNoInteractions() {

        verifyNoInteractions(inventoryRepository);
    }

    //                            VERIFY NO MORE INTERACTIONS

    @Test
    void shouldVerifyNoMoreInteractions() {

        inventoryService.removeProduct(100);

        verify(inventoryRepository).removeProduct(100);

        verifyNoMoreInteractions(inventoryRepository);
    }

    //                             THEN THROW

    @Test
    void shouldThrowExceptionWhenFindByCodeFails() {

        when(inventoryRepository.findByCode(100))
                .thenThrow(new IllegalStateException("Repository failure"));

        assertThrows(
                IllegalStateException.class,
                () -> inventoryService.findByCode(100)
        );

        verify(inventoryRepository).findByCode(100);
    }

    //                            THEN ANSWER

    @Test
    void shouldAnswerFindByCodeDynamically() {

        Product product = new Product(
                "Keyboard", 100, new BigDecimal("150.00"), 10
        );

        when(inventoryRepository.findByCode(anyInt()))
                .thenAnswer(invocation -> {

                    Integer requestedCode = invocation.getArgument(0);

                    if (requestedCode == 100) {
                        return product;
                    }

                    return null;
                });

        Product resultFound = inventoryService.findByCode(100);
        Product resultNotFound = inventoryService.findByCode(999);

        assertEquals(product, resultFound);
        assertNull(resultNotFound);

        verify(inventoryRepository, times(2)).findByCode(anyInt());
    }

    //                            DO RETURN

    @Test
    void shouldUseDoReturnToConfigureMock() {

        Product product = new Product(
                "Mouse", 200, new BigDecimal("80.00"), 15
        );

        doReturn(product)
                .when(inventoryRepository)
                .findByCode(200);

        Product result = inventoryService.findByCode(200);

        assertEquals(product, result);
        verify(inventoryRepository).findByCode(200);
    }

    //                            DO ANSWER

    @Test
    void shouldUseDoAnswerToCaptureRegisteredProduct() {

        Product product = new Product(
                "Headset", 300, new BigDecimal("250.00"), 8
        );

        AtomicReference<Product> receivedProduct = new AtomicReference<>();

        doAnswer(invocation -> {

            Product argument = invocation.getArgument(0);

            receivedProduct.set(argument);

            return null;

        }).when(inventoryRepository).addProduct(any(Product.class));

        inventoryService.registerProduct(product);

        assertSame(product, receivedProduct.get());
        verify(inventoryRepository).addProduct(product);
    }

    //                            ARGUMENT MATCHERS

    @Test
    void shouldUseArgumentMatchers() {

        Product product = new Product(
                "Keyboard", 100, new BigDecimal("150.00"), 10
        );

        inventoryService.registerProduct(product);
        inventoryService.updateQuantity(100, 25);

        verify(inventoryRepository).addProduct(same(product));

        verify(inventoryRepository).updateQuantity(
                eq(100),
                eq(25)
        );
    }

    //                             CAPTURE MULTIPLE ARGUMENTS

    @Test
    void shouldCaptureMultipleRegisteredProducts() {

        Product firstProduct = new Product(
                "Keyboard", 100, new BigDecimal("150.00"), 10
        );

        Product secondProduct = new Product(
                "Mouse", 200, new BigDecimal("80.00"), 15
        );

        inventoryService.registerProduct(firstProduct);
        inventoryService.registerProduct(secondProduct);

        ArgumentCaptor<Product> captor =
                ArgumentCaptor.forClass(Product.class);

        verify(inventoryRepository, times(2))
                .addProduct(captor.capture());

        List<Product> capturedProducts = captor.getAllValues();

        assertEquals(2, capturedProducts.size());
        assertSame(firstProduct, capturedProducts.get(0));
        assertSame(secondProduct, capturedProducts.get(1));
    }

    //                             ARGTHAT

    @Test
    void shouldMatchProductUsingArgThat() {

        Product product = new Product(
                "Keyboard", 100, new BigDecimal("150.00"), 10
        );

        inventoryService.registerProduct(product);

        verify(inventoryRepository).addProduct(
                argThat(candidate ->
                        candidate != null && candidate.getCode() == 100
                )
        );
    }

    //                            FAILURE PROPAGATION

    @Test
    void shouldPropagateRepositoryFailureDuringUpdate() {

        doThrow(new IllegalStateException("Update failed"))
                .when(inventoryRepository)
                .updateQuantity(100, 50);

        assertThrows(
                IllegalStateException.class,
                () -> inventoryService.updateQuantity(100, 50)
        );

        verify(inventoryRepository).updateQuantity(100, 50);
    }

    //                             TEST ISOLATION

    @Test
    void shouldStartWithFreshMockForEachTest() {

        verifyNoInteractions(inventoryRepository);
    }

    //                            COMBINED MOCKITO TEST

    @Test
    void shouldCombineMockitoFeaturesInOneTest() {

        Product product = new Product(
                "Monitor", 500, new BigDecimal("1200.00"), 5
        );

        inventoryService.registerProduct(product);
        inventoryService.updateQuantity(500, 20);

        ArgumentCaptor<Product> captor =
                ArgumentCaptor.forClass(Product.class);

        InOrder inOrder = inOrder(inventoryRepository);

        inOrder.verify(inventoryRepository).addProduct(captor.capture());
        inOrder.verify(inventoryRepository).updateQuantity(eq(500), eq(20));

        assertSame(product, captor.getValue());

        verify(inventoryRepository, times(1)).addProduct(any(Product.class));
        verify(inventoryRepository, times(1)).updateQuantity(500, 20);

        verifyNoMoreInteractions(inventoryRepository);
    }
}
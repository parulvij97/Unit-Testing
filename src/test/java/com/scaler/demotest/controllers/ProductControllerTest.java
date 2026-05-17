package com.scaler.demotest.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import static org.springframework.test.util.AssertionErrors.assertEquals;

@SpringBootTest
public class ProductControllerTest {
// assuming we have a package called controllers(same as it is package we have to make in the test class)
// and inside that we have productController for which we have to write the test case for the method getAllProducts() which is inside the productcontroller

    @Autowired
    private ProductController productController;

    @MockitoBean
    @Qualifier("fakeStoreService")
    private ProductService productService;

    @Test
    public void testGetAllProducts() {
        Product p1=new Product();
        p1.setTitle("Product1");
        p1.setId(1L);
        p1.setDescription("Awesome Product 1");

        Product p2=new Product();
        p2.setTitle("Product2");
        p2.setId(2L);
        p2.setDescription("Awesome Product 2");

        List<Product> products=new ArrayList<>();
        products.add(p1);
        products.add(p2);
        when(productService.getAllProducts()).thenReturn(products);

        ResponseEntity<List<Product>> responseEntity=productController.getAllProducts();
        List<Product> prodts=responseEntity.getBody();

        assertEquals(2,prodts.size());
        assertEquals("Awesome Product 1",prodts.get(0).getDescription());
        assertEquals("Product1",prodts.get(0).getTitle());
    }

    @Test
    public void testGetAllProductsExceptionThrownWhenCalled(){
        // for example: List<Product> p= productService.getAllProducts();
        // try{
        //     List<Product> p= productService.getAllProducts();
        // }catch(Exception e){.... } something like this situation is there assume

        when(productService.getAllProducts()).thenThrow(ProductNotFoundException.class);

        assertThrows(ProductNotFoundException.class,()-> productController.getAllProducts());
        // this is the syntax that we have to remember

    }

}

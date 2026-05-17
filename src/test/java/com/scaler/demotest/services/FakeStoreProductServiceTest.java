package com.scaler.demotest.services;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.skyscreamer.jsonassert.JSONAssert.assertEquals;

@SpringBootTest
public class FakeStoreProductServiceTest {

    private RestTemplate restTemplate= Mockito.mock(RestTemplate.class);
    private RedisTemplate redisTemplate=Mockito.mock(RedisTemplate.class);
    private FakeStoreProductService fakeStoreProductService=new FakeStoreProductService(restTemplate,redisTemplate);
    private ValueOperations valueOperations=Mockito.mock(ValueOperations.class);
    @Test
    public void testGetSingleProductWhenDataIsInCache(){
        Product testProduct=new Product();
        testProduct.setTile("Test Product");
        when(redisTemplate.opsForValue()).thenReturen(valueOperations);// because it gives error opsForValue is null so we have to mock this method also
        when(valueOperations.get("1")).thenReturn(testProduct);
        // because opsforvalue returns ValueOperations
        Product productFromCache=fakeStoreProductService.getSingleProduct(1);
        assertEquals("Test Product",productFromCache.getTitle());
        //in this scenario we are checking if the product is in cache
    }

    @Test
    public void testGetSingleProductWhenDataIsNotInCache(){
        when(redisTemplate.opsForValue()).thenReturen(valueOperations);// because it gives error opsForValue is null so we have to mock this method also
        when(valueOperations.get("1")).thenReturn(null);
        // we are assuming that it will return the correct response
        FakeStoreProductDto fakeStoreProductDto=new FakeStoreProductDto();
        fakeStoreProductDto.setTitle("Test Product");

        ResponseEntity<FakeStoreProductDto> responseEntity=new ResponseEntity<>(fakeStoreProductDto,HttpStatusCode.valueOf(200));
        when(restTemplate.getForEntity("https://fakestoreapi.com/products/1",FakeStoreProductDto.class)).thenReturn(responseEntity);
        Product product=fakeStoreProductService.getSingleProduct(1);
        assertEquals("Test Product", product.getTitle());
        // it means it will(below line) verify on valueoperations, 1 time set is called with anyvalue or not if its then it will pass teh etst
        // because on valueoperations set is called that why we have written verify(valueoperations)
        verify(valueOperations,times(1)).set(any(),any());
        // if we mention here 2 means it should call 2 times this set method if it doesnt call exactly 2 times it will fail


    }

}

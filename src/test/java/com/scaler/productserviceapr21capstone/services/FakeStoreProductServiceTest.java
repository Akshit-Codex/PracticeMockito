package com.scaler.productserviceapr21capstone.services;

import com.scaler.productserviceapr21capstone.dtos.FakeStoreResponseDto;
import com.scaler.productserviceapr21capstone.exceptions.ProductNotFoundException;
import com.scaler.productserviceapr21capstone.models.Product;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@SpringBootTest
class FakeStoreProductServiceTest
{
    @MockitoBean
    RestTemplate restTemplate;

    @Autowired
    FakeStoreProductService fakeStoreProductService;

//    RestTemplate restTemplate = Mockito.mock(RestTemplate.class);
//    FakeStoreProductService fakeStoreProductService=new FakeStoreProductService(restTemplate);

    private FakeStoreResponseDto getDummyFakeStoreResponseDto()
    {
        FakeStoreResponseDto dummyFakeStoreResponseDto = new FakeStoreResponseDto();
        dummyFakeStoreResponseDto.setId(1L);
        dummyFakeStoreResponseDto.setTitle("title");
        dummyFakeStoreResponseDto.setDescription("description");
        dummyFakeStoreResponseDto.setImage("img.url.dummy");
        dummyFakeStoreResponseDto.setPrice(1.0);
        dummyFakeStoreResponseDto.setCategory("category");

        return dummyFakeStoreResponseDto;
    }

    @Test
    public void testGetProductByIdReturnsProduct() throws ProductNotFoundException
    {
        FakeStoreResponseDto dummyFakeStoreResponseDto = getDummyFakeStoreResponseDto();

        when(restTemplate.getForObject(
                "https://fakestoreapi.com/products/1" ,
                FakeStoreResponseDto.class)).thenReturn(dummyFakeStoreResponseDto);

        Product product=fakeStoreProductService.getProductById(1L);

        assertEquals(1L,product.getId());
        assertEquals("title",product.getName());
        assertEquals("description",product.getDescription());
        assertEquals("img.url.dummy",product.getImageUrl());
        assertEquals(1.0,product.getPrice());
        assertEquals("category",product.getCategory().getName());
    }

    @Test
    public void testGetProductByIdThrowsExceptionOnValueNull() throws ProductNotFoundException
    {
        when(restTemplate.getForObject(
                "https://fakestoreapi.com/products/1" ,
                FakeStoreResponseDto.class)).thenReturn(null);

        //Product product=fakeStoreProductService.getProductById(1L);
        //This above line is not required as below we are already ACTING AND ASSERTING WITH THE HELP OF
        // assertThrows Function, the first argument is the exception it returns, and the second argument is
        // what it will return.

        //Act & Assert
        assertThrows(ProductNotFoundException.class,
                ()->fakeStoreProductService.getProductById(1L));
    }

    @Test
    public void testCreateProductReturnsProduct()
    {
        FakeStoreResponseDto dummyFakeStoreResponseDto = getDummyFakeStoreResponseDto();

        when(restTemplate.postForObject(
                eq("https://fakestoreapi.com/products"),
                any(),
                eq(FakeStoreResponseDto.class))).thenReturn(dummyFakeStoreResponseDto);

        Product product=fakeStoreProductService.createProduct("title","description",
                1.0,"img.url.dummy","category");

        assertEquals(1L,dummyFakeStoreResponseDto.getId());
        assertEquals("title",dummyFakeStoreResponseDto.getTitle());
        assertEquals("description",dummyFakeStoreResponseDto.getDescription());
        assertEquals("img.url.dummy",dummyFakeStoreResponseDto.getImage());
        assertEquals(1.0,dummyFakeStoreResponseDto.getPrice());
        assertEquals("category",dummyFakeStoreResponseDto.getCategory());
    }

    @Test
    public void testCreateProductReturnsProductVerifyAPICalls()
    {
        // We are creating this function to verify how many times postForObject was called.
        // So we are using verify function.

        FakeStoreResponseDto dummyFakeStoreResponseDto = getDummyFakeStoreResponseDto();

        when(restTemplate.postForObject(
                eq("https://fakestoreapi.com/products"),
                any(),
                eq(FakeStoreResponseDto.class))).thenReturn(dummyFakeStoreResponseDto);

        Product product=fakeStoreProductService.createProduct("title","description",
                1.0,"img.url.dummy","category");

        verify(restTemplate,times(1)).postForObject(
            eq("https://fakestoreapi.com/products"),
            any(),
            eq(FakeStoreResponseDto.class));
    }
}
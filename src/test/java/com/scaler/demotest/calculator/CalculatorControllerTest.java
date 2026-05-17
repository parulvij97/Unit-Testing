package com.scaler.demotest.calculator;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.mockito.Mockito.when;

@SpringBootTest
public class CalculatorControllerTest {

    //private AddService addService= Mockito.mock(AddService.class);
    // instead of this private CalculatorController controller=new CalculatorController(addService);
    @Autowired
    private CalculatorController controller;
    @MockitoBean
    private AddService addService;
    // so we write 3 things sprinboottest annotation,autowired,mockitobean so to avoid writing 2 omitted lines
    
    @Test
    public void testAdd(){
        when(addService.add(10,5)).thenReturn(15);
        int a=10;
        int b=5;
        int expectedResult=15;
        int result=controller.add(a,b);
        // then we check if(result==expectedResult) pass the test here comes the JUnit
        Assertions.assertEquals(expectedResult,result);
        // we have a class called assertions and we have a static method inside it -> assertEquals()
        //it takes in this format firstly the expectedOutput and then the result we are getting
        // now someone has to call this class make object of it and call this test so for that
        // so for that we have junit provides us with the annotation @Test
        // @Test does-
    }
}

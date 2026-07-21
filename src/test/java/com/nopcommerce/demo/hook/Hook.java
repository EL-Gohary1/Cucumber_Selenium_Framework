package com.nopcommerce.demo.hook;

import com.nopcommerce.demo.base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hook extends BaseTest {

    @Before
    public void setup(){
        startDriver();
    }

    @After
    public  void teardown(){
        stopDriver();
    }
}

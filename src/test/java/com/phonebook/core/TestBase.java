package com.phonebook.core;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeMethod;

public class TestBase {

    public static  String TOKEN ="eyJhbGciOiJIUzI1NiJ9.eyJyb2xlcyI6WyJST0xFX1VTRVIiXSwic3ViIjoiZW5pZ21hMjAyNUBtYWlsLmNvbSIsImlzcyI6IlJlZ3VsYWl0IiwiZXhwIjoxNzU3NTcyNDM2LCJpYXQiOjE3NTY5NzI0MzZ9.WSlbW-GOSCIhnZzbBqqogZYrxdDaSaQEKRu47eQbKYU";
    public static String AUTH = "Authorization";

    @BeforeMethod
    public void init(){
        RestAssured.baseURI = "https://contactapp-telran-backend.herokuapp.com";
        RestAssured.basePath="v1";

    }
}

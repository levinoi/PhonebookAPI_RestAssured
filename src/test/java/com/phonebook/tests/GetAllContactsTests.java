package com.phonebook.tests;

import com.phonebook.core.TestBase;
import com.phonebook.dto.AllContactsDto;
import com.phonebook.dto.ContactDto;
import lombok.ToString;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class GetAllContactsTests extends TestBase {


    @Test
    public void getAllContactsSuccessTest(){
        AllContactsDto contactsDto = given()
                .header(AUTH, TOKEN)
                .when()
                .get("contacts")
                .then()
                .assertThat().statusCode(200)
                .extract().response().as(AllContactsDto.class);

       for (ContactDto contact:contactsDto.getContacts()){
           System.out.println(contact.getId() +  " *****  "+ contact.getName());
       }
    }


    @Test
    public void getAllContactsWithInvalidToken(){
        given()
                .header(AUTH, "dfvdfv")
                .when()
                .get("contacts")
                .then()
                .assertThat().statusCode(401)
                .assertThat().body("error", equalTo("Unauthorized"));

    }
}

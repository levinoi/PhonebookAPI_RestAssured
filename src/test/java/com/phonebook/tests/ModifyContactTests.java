package com.phonebook.tests;

import com.phonebook.core.TestBase;
import com.phonebook.dto.AuthRequestDto;
import com.phonebook.dto.ContactDto;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.phonebook.data.ObjectsData.contactDto;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class ModifyContactTests extends TestBase {
    String id;

    @BeforeMethod
    public void preRequest() {
        String message = given() // required
                .contentType(ContentType.JSON)
                .body(contactDto)
                .header(AUTH, TOKEN)
                .when()
                .post("contacts")// CRUD
                .then() // required
                .assertThat().statusCode(200)
                .extract().path("message");

        String[] split = message.split(": ");
        id = split[1];

    }

    @Test
    public void updateContactTest() {
        given() // required
                .contentType(ContentType.JSON)
                .body(ContactDto.builder()
                        .id(id)
                        .name("Jack")
                        .lastName("London")
                        .email("jaack@gmail.com")
                        .phone("222222222222")
                        .address("address 134-324")
                        .description("description")
                        .address("updated address"))
                .header(AUTH, TOKEN)
                .when()
                .put("contacts") // CRUD
                .then() // required
                .assertThat().statusCode(200)
                .assertThat().body("message", equalTo("Contact was updated"));

    }
}

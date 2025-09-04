package com.phonebook.tests;

import com.phonebook.core.TestBase;
import com.phonebook.dto.ContactDto;
import com.phonebook.dto.ErrorDto;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class AddContactTests  extends TestBase {

        ContactDto contactDto = ContactDto.builder()
                .name("Jack")
                .lastName("London")
                .email("jaack@gmail.com")
                .phone("222222222222")
                .address("address 134-324")
                .description("description")
                .build();

@Test
        public void addContactSuccessTest(){
          //  String message =
                    given() // required
                    .contentType(ContentType.JSON)
                    .body(contactDto)
                    .header(AUTH, TOKEN)
                    .when()
                    .post("contacts")// CRUD
                    .then() // required
                    .assertThat().statusCode(200)
              //      .extract().path("message");
                    .assertThat().body("message", containsString("Contact was added!"));
          //System.out.println("message = " + message);
        }

        @Test
    public void addContactWithoutNameTest(){
          //  ErrorDto errorDto =
                    given()
                    .header(AUTH, TOKEN)
                    .contentType(ContentType.JSON)
                    .body(ContactDto.builder()
                            .lastName("Kan")
                            .email("kan@gm.com")
                            .phone("1234567890")
                            .address("Berlin")
                            .description("goalkeeper")
                            .build())
                    .when()
                    .post("contacts").then()
                    .assertThat().statusCode(400)
                            .assertThat().body("message.name", containsString("must not be blank"));
                 //   .extract().response().as(ErrorDto.class);

         //   System.out.println(errorDto.getError() +"*****" + errorDto.getMessage());
        }

        @Test
        public void addContactWithInvalidPhoneTest(){
       //     ErrorDto errorDto =
                    given()
                    .header(AUTH, TOKEN)
                    .contentType(ContentType.JSON)
                    .body(ContactDto.builder()
                            .name("Oliver")
                            .lastName("Kan")
                            .email("kan@gm.com")
                            .phone("1290")
                            .address("Berlin")
                            .description("goalkeeper")
                            .build())
                    .when()
                    .post("contacts").
                    then().assertThat().statusCode(400)
                            .assertThat().body(equalTo("Phone number must contain only digits!"));
              //      .extract().response().as(ErrorDto.class);

           // System.out.println("errorDto = " + errorDto.getMessage());


        }


}

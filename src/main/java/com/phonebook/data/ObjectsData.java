package com.phonebook.data;

import com.phonebook.dto.ContactDto;

public class ObjectsData {

   public static ContactDto contactDto = ContactDto.builder()
            .name("Jack")
            .lastName("London")
            .email("jaack@gmail.com")
            .phone("222222222222")
            .address("address 134-324")
            .description("description")
            .build();

}

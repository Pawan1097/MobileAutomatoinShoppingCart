package com.practice;


import lombok.*;
import lombok.experimental.FieldDefaults;


@Setter
@Getter
@AllArgsConstructor
@Builder(toBuilder = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ContactsEntity {
    String emailId;
    String orderIds;
    String testMessage;
}
